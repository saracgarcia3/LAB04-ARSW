# ​ 📚 Blueprints – ARSW LAB04

Este laboratorio implementa un sistema para gestionar planos (**Blueprints**) usando **Spring Boot** y una **persistencia en memoria**. La aplicación expone una **API REST** para consultar, crear y modificar planos, y aplica **filtros** antes de retornar los datos. Se utilizan anotaciones de Spring para la inyección de dependencias y una arquitectura por capas (Controller, Service , Persistence, Model).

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
![alt text](image-5.png)</p>

- Para ejecutarlo: 
```java
mvn spring-boot:run
```
<p align="center"> 
![alt text](image-6.png)
</p>

- **Controlador REST** (`BlueprintAPIController`) con endpoints:

  - `GET /blueprints` → Muestra todos los planos
    
    <p align="center"> 
    ![alt text](image.png)
    </p>

  - `GET /blueprints/{author}` → planos por autor, en estecaso 1 o 2

     <p align="center">
    ![alt text](image-1.png)
    </p>

  - `GET /blueprints/{author}/{plano}` → plano específico
    <p align="center">
    ![alt text](image-3.png)
    </p>

- ▶️​ Pruebas rápidas:
```bash
  mvn clean package -DskipTests
  mvn spring-boot:run
  # http://localhost:8080/blueprints
  # http://localhost:8080/blueprints/autor1
  # http://localhost:8080/blueprints/autor1/plano1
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
    ![alt text](image-1.png)
</p>

- Luego seguimos con el comando de PUT: 

```java
curl -i -X PUT http://localhost:8080/blueprints/autor3/nuevoPlano -H "Content-Type: application/json" -H "Accept: application/json" -d "{""points"":[{""x"":100,""y"":100},{""x"":120,""y"":120},{""x"":140,""y"":140}]}"
```

aca van fotoooooos

- Probamos ahora cuando apuntamos a un plano inexistente: 

fotoooooo

- Ahora cuando no agregamos bien todos los campos: 

fotoooooos




