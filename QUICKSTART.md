# 🚀 Guía de Inicio Rápido - API Rastro Test Automation

## ✅ Fase 1: Authentication - COMPLETADA

### 📦 Componentes Implementados

#### Estructura del Proyecto

```
✅ pom.xml                          # Configuración Maven
✅ serenity.properties              # Configuración Serenity
✅ sonar-project.properties         # Configuración SonarQube
✅ .gitlab-ci.yml                   # Pipeline CI/CD
✅ .gitignore                       # Archivos ignorados
✅ README.md                        # Documentación principal
✅ run-tests.sh                     # Script de ejecución

✅ Config
  ├── EnvironmentConfig.java       # Gestión de ambientes
  ├── ApiConfig.java                # Configuración REST Assured
  └── TestContext.java              # Contexto compartido

✅ Models
  ├── request/
  │   ├── LoginRequest.java
  │   └── RegisterRequest.java
  └── response/
      ├── LoginResponse.java
      ├── RegisterResponse.java
      └── ErrorResponse.java

✅ Services
  ├── base/
  │   ├── IApiService.java          # Interface
  │   └── BaseApiService.java       # Clase base
  └── AuthService.java              # Servicio de autenticación

✅ Utils
  ├── JsonUtils.java                # Utilidades JSON
  └── RandomDataGenerator.java     # Generador de datos

✅ Data Provider
  └── CsvDataProvider.java          # Lector CSV

✅ Step Definitions
  ├── hooks/Hooks.java              # Setup/Teardown
  └── AuthSteps.java                # Steps de autenticación

✅ Features (Gherkin)
  ├── login.feature                 # 7 escenarios
  ├── register.feature              # 5 escenarios
  └── logout.feature                # 4 escenarios

✅ Test Runners
  ├── TestRunner.java               # Runner principal
  ├── SmokeTestRunner.java          # Smoke tests
  └── RegressionRunner.java         # Regresión

✅ Test Data
  └── users.csv                     # Datos de usuarios

✅ Configuration
  ├── local.properties              # Ambiente local
  ├── dev.properties                # Ambiente desarrollo
  ├── staging.properties            # Ambiente staging
  └── logback-test.xml              # Configuración logs
```

---

## 🏁 Primeros Pasos

### 1. Verificar Requisitos

```bash
# Java 17+
java -version

# Maven 3.8+
mvn -version

# Git
git --version
```

### 2. Compilar el Proyecto

```bash
cd /Users/3shu/apps/qa-automation/qa-ratro-api

# Compilar
mvn clean compile

# Debería ver: BUILD SUCCESS
```

### 3. Ejecutar Pruebas (Modo Interactivo)

```bash
# Usar el script helper
./run-tests.sh

# Menú interactivo:
# 1. Compile Project
# 2. Run All Tests
# 3. Run Smoke Tests
# 4. Run Regression Tests
# 5. Run Authentication Tests
# 6. Generate Reports
# 7. Open Reports
# 8. Clean Project
# 9. Run with Specific Environment
# 0. Exit
```

### 4. Ejecutar Pruebas (Línea de Comandos)

```bash
# Smoke tests (rápidos)
mvn verify -Dcucumber.filter.tags="@smoke"

# Regression tests (completos)
mvn verify -Dcucumber.filter.tags="@regression"

# Authentication tests (Fase 1)
mvn verify -Dcucumber.filter.tags="@authentication"

# Todas las pruebas
mvn clean verify

# Con ambiente específico
mvn verify -Denv=dev
```

### 5. Ver Reportes

```bash
# Generar reportes
mvn serenity:aggregate

# Abrir en navegador
open target/site/serenity/index.html
```

---

## 🎯 Escenarios Implementados

### Login (7 escenarios)

- ✅ Login exitoso con credenciales válidas (@smoke)
- ✅ Login con diferentes roles (Admin, Analyst, Viewer)
- ✅ Login fallido con contraseña incorrecta
- ✅ Login fallido con datos inválidos (5 ejemplos)
- ✅ Protección contra fuerza bruta
- ✅ Login con cuenta desactivada

### Register (5 escenarios)

- ✅ Registro exitoso de nuevo usuario (@smoke)
- ✅ Registro con diferentes roles desde CSV
- ✅ Registro fallido con datos inválidos (3 ejemplos)
- ✅ Registro fallido con email duplicado
- ✅ Protección contra SQL injection y XSS (2 ejemplos)

### Logout (4 escenarios)

- ✅ Logout exitoso con sesión activa (@smoke)
- ✅ Logout con diferentes roles (3 ejemplos)
- ✅ Logout fallido sin autenticación
- ✅ Logout con token inválido

**Total: 16 escenarios base + ejemplos = ~30 casos de prueba**

---

## 🔧 Configuración de Ambiente

### Configurar Base URL

#### Opción 1: Variables de Entorno

```bash
export BASE_URL=http://localhost:8080
export ENV=local
mvn verify
```

#### Opción 2: Archivo Properties

Editar `src/test/resources/config/local.properties`:

```properties
base.url=http://localhost:8080
api.version=v1
api.timeout=30000
```

#### Opción 3: Línea de Comandos

```bash
mvn verify -DBASE_URL=http://localhost:8080
```

---

## 📊 Estructura de Reportes Serenity

Después de ejecutar las pruebas, los reportes estarán en:

```
target/site/serenity/
├── index.html              # Dashboard principal ⭐
├── capabilities.html       # Por capabilities
├── features/
│   └── authentication/
│       ├── login.html      # Resultados de login
│       ├── register.html   # Resultados de registro
│       └── logout.html     # Resultados de logout
└── tags/
    ├── smoke.html          # Tests críticos
    └── regression.html     # Suite completa
```

### Información en los Reportes:

- ✅ Resultados de cada escenario
- ✅ Request/Response completos
- ✅ Headers y Body
- ✅ Tiempos de respuesta
- ✅ Screenshots de errores
- ✅ Stack traces de fallos
- ✅ Estadísticas y métricas

---

## 🐛 Troubleshooting

### Error: "Cannot find Java"

```bash
# macOS con Homebrew
brew install openjdk@17
export JAVA_HOME=$(/usr/libexec/java_home -v 17)

# Verificar
java -version
```

### Error: "Cannot find Maven"

```bash
# macOS con Homebrew
brew install maven

# Verificar
mvn -version
```

### Error: "Connection refused" en las pruebas

- ✅ Verificar que la API está corriendo
- ✅ Verificar el BASE_URL en properties
- ✅ Verificar el puerto (default: 8080)

```bash
# Verificar si el puerto está en uso
lsof -i :8080

# Configurar otro puerto
export BASE_URL=http://localhost:3000
```

### Los reportes no se generan

```bash
# Limpiar y regenerar
mvn clean
mvn verify
mvn serenity:aggregate

# Verificar que existe el directorio
ls -la target/site/serenity/
```

---

## 📝 Comandos Rápidos

```bash
# Compilar sin ejecutar pruebas
mvn clean compile

# Ejecutar solo smoke tests (rápido)
mvn verify -Dcucumber.filter.tags="@smoke"

# Ejecutar excluyendo WIP y Skip
mvn verify -Dcucumber.filter.tags="not @skip and not @wip"

# Ejecutar con logs detallados
mvn verify -X

# Limpiar todo
mvn clean

# Generar reportes sin ejecutar pruebas
mvn serenity:aggregate

# Ver árbol de dependencias
mvn dependency:tree

# Actualizar dependencias
mvn versions:display-dependency-updates
```

---

## 🎨 Personalización

### Agregar Nuevos Datos de Prueba

Editar `src/test/resources/testdata/users.csv`:

```csv
scenario,username,email,password,firstName,lastName,expectedStatus,description
mi_nuevo_caso,test_user,test@mail.com,Test123!,Test,User,201,Mi descripción
```

### Agregar Nuevos Escenarios

1. Editar el archivo `.feature` correspondiente
2. Agregar el escenario en Gherkin
3. Ejecutar las pruebas
4. Si faltan steps, implementarlos en `AuthSteps.java`

### Cambiar Tags

En los archivos `.feature`, modificar los tags:

```gherkin
@smoke @happy-path @mi-nuevo-tag
Escenario: Mi nuevo escenario
```

---

## 🚦 Estados de las Pruebas

### Tags Disponibles

- `@smoke` - Pruebas críticas (ejecutar siempre)
- `@regression` - Suite completa
- `@happy-path` - Casos positivos
- `@non-happy-path` - Casos negativos
- `@security` - Pruebas de seguridad
- `@csv-data` - Usa datos desde CSV
- `@skip` - Omitir en ejecución
- `@wip` - Work in progress

### Ejecutar por Tags

```bash
# Solo smoke
mvn verify -Dcucumber.filter.tags="@smoke"

# Solo happy path
mvn verify -Dcucumber.filter.tags="@happy-path"

# Happy path Y smoke
mvn verify -Dcucumber.filter.tags="@smoke and @happy-path"

# Smoke O regression
mvn verify -Dcucumber.filter.tags="@smoke or @regression"

# Todo excepto skip
mvn verify -Dcucumber.filter.tags="not @skip"
```

---

## 📈 Próximos Pasos

### Fase 2: User Management (Próxima)

- Crear usuarios
- Listar usuarios
- Actualizar usuarios
- Desactivar usuarios

### Fase 3: Tracking Operations

- Crear tracking
- Consultar tracking
- Actualizar estado
- Confirmar entrega

### Fase 4: Store Management

- CRUD de tiendas

### Fase 5: Carrier Management

- CRUD de carriers

---

## 💡 Consejos

1. **Ejecutar smoke tests primero**: Son rápidos y validan lo esencial
2. **Usar el script helper**: `./run-tests.sh` es más amigable
3. **Revisar los reportes**: Tienen información muy detallada
4. **Mantener CSV actualizado**: Facilita el mantenimiento
5. **Usar tags apropiadamente**: Organiza mejor las ejecuciones

---

## 📞 Soporte

- **Documentación completa**: Ver `AGENTS.md`
- **Ejemplos**: Ver archivos `.feature`
- **Logs**: `target/logs/test-automation.log`

---

**¡Framework listo para usar!** 🎉

Ejecuta: `./run-tests.sh` para comenzar.
