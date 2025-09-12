# ​ 📚 Blueprints – ARSW LAB04

Este laboratorio implementa un sistema para gestionar planos (**Blueprints**) usando **Spring Boot** y una **persistencia en memoria**. La aplicación expone una **API REST** para consultar, crear y modificar planos, y aplica **filtros** antes de retornar los datos. Se utiliza una arquitectura por capas (Controller, Service , Persistence, Model).

---

## ✅​ Parte 1

- Proyecto levantado con **Spring Boot**  y `Application.java` con `@SpringBootApplication`.
- Integración de los **beans del lab03 previo** (model, services, persistence y filters) **sin** copiar configuraciones antiguas de configuración.
- **Persistencia en memoria** (`InMemoryBlueprintPersistence`) con datos de mas de 3 planos y 2 del mismo autor.
- **Servicio** (`BlueprintsServices`) que aplica el **filtro activo** (`BlueprintFilter` con `applyOne`/`apply(Set)`) antes de responder.

- Para compilar el proyecto usamos:
  
```java
mvn clean package -DskipTests
```
<p align="center"> 
<img width="921" height="463" alt="image" src="https://github.com/user-attachments/assets/3fe0e66f-c61a-4df8-a450-b30437d215bb" />
</p>

- Para ejecutarlo:
  
```java
mvn spring-boot:run
```

<p align="center"> 
<img width="921" height="499" alt="image" src="https://github.com/user-attachments/assets/ede61cb3-5103-449b-9064-ac0ddf0641ba" />
</p>

- **Controlador REST** (`BlueprintAPIController`) con endpoints:

  - `GET /blueprints` → Muestra todos los planos
    
<p align="center"> 
<img width="849" height="1070" alt="image" src="https://github.com/user-attachments/assets/7c4e37d2-0921-4ffe-a247-51e9e04dd67d" />
</p>

  - `GET /blueprints/{author}` → planos por autor, en este caso 1 o 2

<p align="center">
<img width="711" height="800" alt="image" src="https://github.com/user-attachments/assets/90180f07-6eac-486d-a8e7-cb5e5ae7a332" />
</p>

  - `GET /blueprints/{author}/{plano}` → plano específico
<p align="center">
<img width="861" height="591" alt="image" src="https://github.com/user-attachments/assets/11b13eb1-7aae-4b71-a552-6f7530036e83" />
</p>

- ▶️​ Pruebas rápidas:
```bash
  mvn clean package -DskipTests
  mvn spring-boot:run
  http://localhost:8080/blueprints
  http://localhost:8080/blueprints/autor1
  http://localhost:8080/blueprints/autor1/plano1
```
## ✅​ Parte 2

- **POST `/blueprints`**: crear un nuevo blueprint.
- **PUT `/blueprints/{author}/{plano}`**: actualizar los puntos de un blueprint existente.
- Manejo de estados HTTP coherentes (**201, 200, 400, 403, 404, 500**).
- El **servicio** (`BlueprintsServices`) delega en la persistencia e **integra el filtro** al leer.
- La **persistencia** es **en memoria**; al reiniciar la app se pierden los cambios.

- ▶️​ Pruebas: 

- Se abre otra terminal para poder llevar acabo el ejercicio, primero empezamos con POST: 

```java
curl -i -X POST http://localhost:8080/blueprints -H "Content-Type: application/json" -H "Accept: application/json" -d "{""author"":""autor3"",""name"":""nuevoPlano"",""points"":[{""x"":5,""y"":5},{""x"":9,""y"":9}]}"
```
<p align="center">
<img width="921" height="121" alt="image" src="https://github.com/user-attachments/assets/d2ba653e-eb81-4885-a8f3-19f56ff13d2f" />
</p>

<p align="center">
<img width="849" height="1050" alt="image" src="https://github.com/user-attachments/assets/4ff62215-3607-4320-b199-fe5237efc2c3" />
</p>

- Luego seguimos con el comando de PUT: 

```java
curl -i -X PUT http://localhost:8080/blueprints/autor3/nuevoPlano -H "Content-Type: application/json" -H "Accept: application/json" -d "{""points"":[{""x"":100,""y"":100},{""x"":120,""y"":120},{""x"":140,""y"":140}]}"
```
<p align="center">
<img width="589" height="101" alt="image" src="https://github.com/user-attachments/assets/3dc0e648-5a9d-465c-a7e7-c3cb1448e40e" />
</p>

<p align="center">
<img width="870" height="469" alt="image" src="https://github.com/user-attachments/assets/633e61ba-de83-428e-b295-fa2994f3473e" />
</p>

- Probamos ahora cuando apuntamos a un plano inexistente: 
<p align="center">
<img width="921" height="104" alt="image" src="https://github.com/user-attachments/assets/bd0ca5d3-ff16-4ec1-b027-72295538fe3b" />
</p>

- Ahora cuando no agregamos bien todos los campos: 

<p align="center">
<img width="921" height="163" alt="image" src="https://github.com/user-attachments/assets/a80cd3f0-86d0-419b-a6b3-31aa43d875f2" />
</p>

## ✅​ Parte 3

- El API atiende **múltiples hilos** → había riesgos de **condiciones de carrera**.
- Problemas detectados: crear con “check-then-act” (duplicados), updates que se pisan y lecturas no seguras.
- Se cambió `HashMap` → **`ConcurrentHashMap`**.
- Operaciones **atómicas**:
  - Crear: `putIfAbsent` ya que evita duplicados.
  - Actualizar: `computeIfPresent` ya que lee-modifica-escribe en un paso.
  - Borrar: `remove`.
- Clave `(autor,name)` **normalizada a minúsculas** para unicidad *case-insensitive*.
- Al actualizar, se crea un **nuevo `Blueprint`** (evita estado mutable compartido).
- Se creo el archivo **ANALISIS_CONCURRENCIA.txt** explicando


