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
