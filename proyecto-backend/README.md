# Proyecto TechGrow Backend

Aplicación backend desarrollada con Spring Boot 3.2.4 y Java 21.

## Requisitos

- **Java**: 21+
- **Maven**: 3.6+
- **Git**: opcional

## Estructura del Proyecto

```
proyecto-backend/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/techgrow/backend/
│   │   │       └── ProyectoBackendApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/
│           └── com/techgrow/backend/
│               └── ProyectoBackendApplicationTests.java
├── pom.xml
├── README.md
└── .gitignore
```

## Instalación y Ejecución

### 1. Compilar el proyecto

```bash
mvn clean install
```

### 2. Ejecutar la aplicación

```bash
mvn spring-boot:run
```

La aplicación estará disponible en: `http://localhost:8080`

### 3. Endpoints disponibles

- `GET /` - Página de inicio
- `GET /api/health` - Estado de la aplicación
- `GET /h2-console` - Consola H2 Database (desarrollo)

## Dependencias

- **Spring Boot Web**: Para crear APIs REST
- **Spring Data JPA**: Para acceso a datos
- **H2 Database**: Base de datos en memoria para desarrollo
- **Lombok**: Reducción de código boilerplate
- **Spring Boot Test**: Testing

## Estructura recomendada para expandir

```
src/main/java/com/techgrow/backend/
├── controller/       # Controladores REST
├── service/          # Lógica de negocio
├── repository/       # Acceso a datos
├── model/            # Entidades JPA
├── dto/              # Data Transfer Objects
├── config/           # Configuración
├── exception/        # Excepciones personalizadas
└── util/             # Utilidades
```

## Desarrollo

Para agregar nuevas funcionalidades:

1. Crea modelos en `model/`
2. Crea repositorios en `repository/`
3. Crea servicios en `service/`
4. Crea controladores en `controller/`

## Base de Datos

El proyecto usa H2 en memoria por defecto. Para cambiar a PostgreSQL o MySQL:

1. Modifica `pom.xml` - reemplaza la dependencia H2
2. Actualiza `application.properties` con la configuración de conexión

## Testing

Ejecutar pruebas:

```bash
mvn test
```

## Build para Producción

```bash
mvn clean package
java -jar target/proyecto-backend-1.0.0.jar
```

## Licencia

MIT
