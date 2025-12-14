# API Rastro - Test Automation Framework

Framework de automatización de pruebas para la API Rastro utilizando REST Assured, Cucumber y Serenity BDD.

## 🚀 Fase 1: Authentication (IMPLEMENTADO)

### ✅ Componentes Implementados

#### Configuración Base

- ✅ `pom.xml` - Configuración Maven con todas las dependencias
- ✅ `serenity.properties` - Configuración de Serenity BDD
- ✅ `sonar-project.properties` - Configuración de SonarQube
- ✅ `.gitlab-ci.yml` - Pipeline CI/CD

#### Modelos (Models)

- ✅ `LoginRequest` - Modelo de request para login
- ✅ `RegisterRequest` - Modelo de request para registro
- ✅ `LoginResponse` - Modelo de response de login
- ✅ `RegisterResponse` - Modelo de response de registro
- ✅ `ErrorResponse` - Modelo de response de error

#### Servicios (Services)

- ✅ `IApiService` - Interface base de servicios
- ✅ `BaseApiService` - Clase base con implementación común
- ✅ `AuthService` - Servicio de autenticación (login, register, logout)

#### Configuración (Config)

- ✅ `EnvironmentConfig` - Configuración de ambientes
- ✅ `ApiConfig` - Configuración de REST Assured
- ✅ `TestContext` - Contexto de prueba compartido

#### Utilidades (Utils)

- ✅ `JsonUtils` - Utilidades JSON
- ✅ `RandomDataGenerator` - Generador de datos aleatorios
- ✅ `CsvDataProvider` - Lector de datos CSV

#### Step Definitions

- ✅ `Hooks` - Hooks de Cucumber (Before/After)
- ✅ `AuthSteps` - Steps de autenticación

#### Features (Gherkin)

- ✅ `login.feature` - Escenarios de login
- ✅ `register.feature` - Escenarios de registro
- ✅ `logout.feature` - Escenarios de logout

#### Test Runners

- ✅ `TestRunner` - Runner principal
- ✅ `SmokeTestRunner` - Runner de smoke tests
- ✅ `RegressionRunner` - Runner de regresión

#### Test Data

- ✅ `users.csv` - Datos de prueba para usuarios

#### Archivos de Configuración

- ✅ `local.properties` - Configuración local
- ✅ `dev.properties` - Configuración desarrollo
- ✅ `staging.properties` - Configuración staging
- ✅ `logback-test.xml` - Configuración de logs

## 📋 Requisitos Previos

- Java 17 o superior
- Maven 3.8+
- IDE (IntelliJ IDEA, Eclipse, VS Code)

## 🔧 Instalación

1. Clonar el repositorio:

```bash
git clone <repository-url>
cd qa-ratro-api
```

2. Compilar el proyecto:

```bash
mvn clean compile
```

## 🧪 Ejecución de Pruebas

### Ejecutar todas las pruebas

```bash
mvn clean verify
```

### Ejecutar solo smoke tests

```bash
mvn verify -Dcucumber.filter.tags="@smoke"
```

### Ejecutar solo regression tests

```bash
mvn verify -Dcucumber.filter.tags="@regression"
```

### Ejecutar pruebas de autenticación

```bash
mvn verify -Dcucumber.filter.tags="@authentication"
```

### Ejecutar con ambiente específico

```bash
mvn verify -Denv=dev
```

### Generar reportes sin ejecutar pruebas

```bash
mvn serenity:aggregate
```

### Ver reportes

```bash
open target/site/serenity/index.html
```

## 📊 Reportes

Los reportes de Serenity BDD se generan en:

```
target/site/serenity/index.html
```

Los reportes incluyen:

- ✅ Resultados de ejecución
- ✅ Screenshots de respuestas API
- ✅ Detalles de request/response
- ✅ Tiempos de respuesta
- ✅ Métricas de cobertura

## 🏗️ Arquitectura

```
src/
├── main/java/com/rastro/automation/
│   ├── config/           # Configuraciones
│   ├── models/           # Modelos de request/response
│   ├── services/         # Servicios de API
│   ├── dataprovider/     # Proveedores de datos
│   └── utils/            # Utilidades
│
└── test/
    ├── java/com/rastro/automation/
    │   ├── runners/      # Test runners
    │   └── stepdefinitions/  # Steps de Cucumber
    │
    └── resources/
        ├── features/     # Archivos .feature
        ├── testdata/     # Datos de prueba CSV
        └── config/       # Configuraciones de ambiente
```

## 📝 Escenarios Implementados

### Login (login.feature)

- ✅ Login exitoso con credenciales válidas
- ✅ Login con diferentes roles (Admin, Analyst, Viewer)
- ✅ Login fallido con contraseña incorrecta
- ✅ Login fallido con datos inválidos
- ✅ Protección contra fuerza bruta
- ✅ Login con cuenta desactivada

### Register (register.feature)

- ✅ Registro exitoso de nuevo usuario
- ✅ Registro con diferentes roles desde CSV
- ✅ Registro fallido con datos inválidos
- ✅ Registro fallido con email duplicado
- ✅ Protección contra SQL injection y XSS

### Logout (logout.feature)

- ✅ Logout exitoso con sesión activa
- ✅ Logout con diferentes roles
- ✅ Logout fallido sin autenticación
- ✅ Logout con token inválido

## 🔐 Variables de Ambiente

Configurar en el archivo `.properties` correspondiente:

```properties
base.url=http://localhost:8080
api.version=v1
api.timeout=30000
```

O usar variables de sistema:

```bash
export BASE_URL=http://localhost:8080
```

## 📈 Métricas de Calidad

El proyecto incluye:

- ✅ Arquitectura SOLID
- ✅ Cobertura de código con JaCoCo
- ✅ Análisis estático con SonarQube
- ✅ Reportes detallados con Serenity BDD
- ✅ CI/CD pipeline con GitLab CI

## 🛠️ Tecnologías

| Tecnología   | Versión | Uso                     |
| ------------ | ------- | ----------------------- |
| Java         | 17      | Lenguaje base           |
| Maven        | 3.8+    | Gestión de dependencias |
| REST Assured | 5.3.2   | Cliente HTTP            |
| Cucumber     | 7.14.0  | BDD Framework           |
| Serenity BDD | 4.0.1   | Reportes                |
| JUnit 5      | 5.10.0  | Test Runner             |
| Lombok       | 1.18.30 | Reducción de código     |

## 📞 Soporte

Para más información, consulte el archivo `AGENTS.md` que contiene la documentación completa del framework.

## 🎯 Próximas Fases

- ⏳ Fase 2: User Management
- ⏳ Fase 3: Tracking Operations
- ⏳ Fase 4: Store Management
- ⏳ Fase 5: Carrier Management

---

**Versión**: 1.0.0 - Fase 1  
**Fecha**: Diciembre 2024  
**Estado**: ✅ Implementado
