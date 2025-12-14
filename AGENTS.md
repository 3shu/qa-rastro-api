# AGENTS QA - Framework de Automatización de Pruebas API Rastro

## 📋 Tabla de Contenidos

- [Descripción General](#descripción-general)
- [Stack Tecnológico](#stack-tecnológico)
- [Arquitectura del Framework](#arquitectura-del-framework)
- [Estructura del Proyecto](#estructura-del-proyecto)
- [Configuración Inicial](#configuración-inicial)
- [Gestión de Datos de Prueba](#gestión-de-datos-de-prueba)
- [Escenarios de Prueba](#escenarios-de-prueba)
- [Reportes y Evidencias](#reportes-y-evidencias)
- [Integración CI/CD](#integración-cicd)
- [SonarQube](#sonarqube)
- [Guía de Mantenimiento](#guía-de-mantenimiento)

---

## Role

Eres un experto en QA Automation, especializado en Java, Maven, REST Assured, Serenity BDD, Cucumber y CI/CD.

## 📖 Descripción General

Framework de automatización de pruebas end-to-end, funcionales e integración para la API Rastro, diseñado con principios SOLID, arquitectura escalable y mantenible. Implementa pruebas de API REST con escenarios happy path y non-happy path, utilizando datos de prueba desde archivos CSV.

### Características Principales

- ✅ Automatización de pruebas REST API
- ✅ Escenarios BDD con Cucumber
- ✅ Data-driven testing desde CSV
- ✅ Reportes detallados con Serenity BDD
- ✅ Captura automática de evidencias
- ✅ Integración CI/CD ready
- ✅ Análisis de código con SonarQube
- ✅ Arquitectura SOLID

---

## 🛠 Stack Tecnológico

| Tecnología      | Versión | Propósito                       |
| --------------- | ------- | ------------------------------- |
| Java            | 17+     | Lenguaje base                   |
| Maven           | 3.8+    | Gestión de dependencias         |
| REST Assured    | 5.3.2   | Cliente HTTP y validaciones API |
| Cucumber        | 7.14.0  | BDD y Gherkin                   |
| Serenity BDD    | 4.0.1   | Reportes y evidencias           |
| JUnit 5         | 5.10.0  | Runner de pruebas               |
| OpenCSV         | 5.8     | Lectura de datos CSV            |
| Jackson         | 2.15.2  | Serialización JSON              |
| Lombok          | 1.18.30 | Reducción de boilerplate        |
| SLF4J + Logback | 2.0.9   | Logging                         |

---

## 🏗 Arquitectura del Framework

### Principios SOLID Aplicados

#### Single Responsibility Principle (SRP)

```
- Cada clase tiene una única responsabilidad
- Separación: Models, Services, Steps, Utils
- Cada endpoint tiene su propio servicio
```

#### Open/Closed Principle (OCP)

```
- Extensible mediante interfaces
- Nuevos endpoints sin modificar código existente
- Configuración mediante archivos externos
```

#### Liskov Substitution Principle (LSP)

```
- Interfaces genéricas para servicios API
- Implementaciones intercambiables
- Contratos bien definidos
```

#### Interface Segregation Principle (ISP)

```
- Interfaces específicas por funcionalidad
- No dependencias innecesarias
- Servicios especializados
```

#### Dependency Inversion Principle (DIP)

```
- Inyección de dependencias
- Acoplamiento a abstracciones
- Configuración centralizada
```

### Capas del Framework

```
┌─────────────────────────────────────────┐
│         Feature Files (Gherkin)         │
│         Scenarios & Examples            │
└──────────────┬──────────────────────────┘
               │
┌──────────────▼──────────────────────────┐
│         Step Definitions                │
│    (Cucumber Glue Code)                 │
└──────────────┬──────────────────────────┘
               │
┌──────────────▼──────────────────────────┐
│         Service Layer                   │
│  (Business Logic & API Calls)           │
└──────────────┬──────────────────────────┘
               │
┌──────────────▼──────────────────────────┐
│         API Client Layer                │
│    (REST Assured Specs)                 │
└──────────────┬──────────────────────────┘
               │
┌──────────────▼──────────────────────────┐
│         Data Provider Layer             │
│      (CSV Readers & Models)             │
└─────────────────────────────────────────┘
```

---

## 📁 Estructura del Proyecto

```
api-rastro-automation/
│
├── pom.xml                                 # Maven configuration
├── serenity.properties                     # Serenity configuration
├── sonar-project.properties                # SonarQube configuration
├── .gitlab-ci.yml / Jenkinsfile           # CI/CD pipelines
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/rastro/automation/
│   │           ├── config/
│   │           │   ├── ApiConfig.java              # API base configuration
│   │           │   ├── EnvironmentConfig.java      # Environment variables
│   │           │   └── TestContext.java            # Test context manager
│   │           │
│   │           ├── models/
│   │           │   ├── request/
│   │           │   │   ├── LoginRequest.java
│   │           │   │   ├── RegisterRequest.java
│   │           │   │   ├── TrackingRequest.java
│   │           │   │   ├── StoreRequest.java
│   │           │   │   └── CarrierRequest.java
│   │           │   │
│   │           │   └── response/
│   │           │       ├── LoginResponse.java
│   │           │       ├── TrackingResponse.java
│   │           │       ├── ErrorResponse.java
│   │           │       └── HealthCheckResponse.java
│   │           │
│   │           ├── services/
│   │           │   ├── base/
│   │           │   │   ├── BaseApiService.java     # Abstract base service
│   │           │   │   └── IApiService.java        # Service interface
│   │           │   │
│   │           │   ├── AuthService.java            # Authentication endpoints
│   │           │   ├── UserService.java            # User management
│   │           │   ├── TrackingService.java        # Tracking operations
│   │           │   ├── StoreService.java           # Store management
│   │           │   ├── CarrierService.java         # Carrier management
│   │           │   ├── RoleService.java            # Role management
│   │           │   └── AuditService.java           # Audit logs
│   │           │
│   │           ├── client/
│   │           │   ├── ApiClient.java              # REST Assured client
│   │           │   ├── RequestSpecBuilder.java     # Request spec factory
│   │           │   └── ResponseValidator.java      # Response validations
│   │           │
│   │           ├── dataprovider/
│   │           │   ├── CsvDataProvider.java        # CSV reader utility
│   │           │   ├── TestDataFactory.java        # Test data builder
│   │           │   └── DataMapper.java             # CSV to POJO mapper
│   │           │
│   │           └── utils/
│   │               ├── JsonUtils.java              # JSON manipulation
│   │               ├── DateUtils.java              # Date formatting
│   │               ├── TokenManager.java           # JWT token handling
│   │               ├── RandomDataGenerator.java    # Dynamic data generation
│   │               └── FileUtils.java              # File operations
│   │
│   ├── test/
│   │   ├── java/
│   │   │   └── com/rastro/automation/
│   │   │       ├── runners/
│   │   │       │   ├── TestRunner.java             # Main test runner
│   │   │       │   ├── SmokeTestRunner.java        # Smoke tests
│   │   │       │   └── RegressionRunner.java       # Regression suite
│   │   │       │
│   │   │       └── stepdefinitions/
│   │   │           ├── hooks/
│   │   │           │   └── Hooks.java              # Before/After hooks
│   │   │           │
│   │   │           ├── AuthSteps.java              # Auth scenarios
│   │   │           ├── UserSteps.java              # User scenarios
│   │   │           ├── TrackingSteps.java          # Tracking scenarios
│   │   │           ├── StoreSteps.java             # Store scenarios
│   │   │           ├── CarrierSteps.java           # Carrier scenarios
│   │   │           ├── RoleSteps.java              # Role scenarios
│   │   │           └── AuditSteps.java             # Audit scenarios
│   │   │
│   │   └── resources/
│   │       ├── features/
│   │       │   ├── authentication/
│   │       │   │   ├── login.feature
│   │       │   │   ├── register.feature
│   │       │   │   ├── logout.feature
│   │       │   │   └── refresh_token.feature
│   │       │   │
│   │       │   ├── users/
│   │       │   │   ├── create_user.feature
│   │       │   │   ├── get_users.feature
│   │       │   │   ├── update_user.feature
│   │       │   │   └── deactivate_user.feature
│   │       │   │
│   │       │   ├── tracking/
│   │       │   │   ├── create_tracking.feature
│   │       │   │   ├── get_trackings.feature
│   │       │   │   ├── update_tracking.feature
│   │       │   │   ├── update_status.feature
│   │       │   │   └── confirm_delivery.feature
│   │       │   │
│   │       │   ├── stores/
│   │       │   │   └── store_management.feature
│   │       │   │
│   │       │   ├── carriers/
│   │       │   │   └── carrier_management.feature
│   │       │   │
│   │       │   ├── roles/
│   │       │   │   └── role_management.feature
│   │       │   │
│   │       │   └── audit/
│   │       │       └── audit_logs.feature
│   │       │
│   │       ├── testdata/
│   │       │   ├── users.csv
│   │       │   ├── tracking.csv
│   │       │   ├── stores.csv
│   │       │   ├── carriers.csv
│   │       │   ├── invalid_data.csv
│   │       │   └── edge_cases.csv
│   │       │
│   │       ├── config/
│   │       │   ├── dev.properties
│   │       │   ├── staging.properties
│   │       │   ├── prod.properties
│   │       │   └── local.properties
│   │       │
│   │       └── logback-test.xml               # Logging configuration
│
└── target/
    └── site/
        └── serenity/                          # Serenity reports output
```

---

## ⚙️ Configuración Inicial

### pom.xml

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
         http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>com.rastro</groupId>
    <artifactId>api-rastro-automation</artifactId>
    <version>1.0.0</version>
    <packaging>jar</packaging>

    <name>API Rastro - Test Automation Framework</name>
    <description>Automated API testing framework using REST Assured, Cucumber, and Serenity BDD</description>

    <properties>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
        <maven.compiler.source>17</maven.compiler.source>
        <maven.compiler.target>17</maven.compiler.target>

        <!-- Dependency Versions -->
        <serenity.version>4.0.1</serenity.version>
        <cucumber.version>7.14.0</cucumber.version>
        <rest-assured.version>5.3.2</rest-assured.version>
        <junit.version>5.10.0</junit.version>
        <opencsv.version>5.8</opencsv.version>
        <jackson.version>2.15.2</jackson.version>
        <lombok.version>1.18.30</lombok.version>
        <slf4j.version>2.0.9</slf4j.version>
        <logback.version>1.4.11</logback.version>

        <!-- Plugin Versions -->
        <maven-surefire-plugin.version>3.1.2</maven-surefire-plugin.version>
        <maven-failsafe-plugin.version>3.1.2</maven-failsafe-plugin.version>
        <maven-compiler-plugin.version>3.11.0</maven-compiler-plugin.version>
        <jacoco-maven-plugin.version>0.8.10</jacoco-maven-plugin.version>

        <!-- SonarQube Properties -->
        <sonar.projectKey>api-rastro-automation</sonar.projectKey>
        <sonar.host.url>http://localhost:9000</sonar.host.url>
        <sonar.coverage.jacoco.xmlReportPaths>${project.build.directory}/site/jacoco/jacoco.xml</sonar.coverage.jacoco.xmlReportPaths>
    </properties>

    <dependencies>
        <!-- Serenity BDD -->
        <dependency>
            <groupId>net.serenity-bdd</groupId>
            <artifactId>serenity-core</artifactId>
            <version>${serenity.version}</version>
        </dependency>
        <dependency>
            <groupId>net.serenity-bdd</groupId>
            <artifactId>serenity-cucumber</artifactId>
            <version>${serenity.version}</version>
        </dependency>
        <dependency>
            <groupId>net.serenity-bdd</groupId>
            <artifactId>serenity-rest-assured</artifactId>
            <version>${serenity.version}</version>
        </dependency>
        <dependency>
            <groupId>net.serenity-bdd</groupId>
            <artifactId>serenity-screenplay</artifactId>
            <version>${serenity.version}</version>
        </dependency>
        <dependency>
            <groupId>net.serenity-bdd</groupId>
            <artifactId>serenity-screenplay-rest</artifactId>
            <version>${serenity.version}</version>
        </dependency>

        <!-- Cucumber -->
        <dependency>
            <groupId>io.cucumber</groupId>
            <artifactId>cucumber-java</artifactId>
            <version>${cucumber.version}</version>
        </dependency>
        <dependency>
            <groupId>io.cucumber</groupId>
            <artifactId>cucumber-junit-platform-engine</artifactId>
            <version>${cucumber.version}</version>
        </dependency>

        <!-- REST Assured -->
        <dependency>
            <groupId>io.rest-assured</groupId>
            <artifactId>rest-assured</artifactId>
            <version>${rest-assured.version}</version>
        </dependency>
        <dependency>
            <groupId>io.rest-assured</groupId>
            <artifactId>json-path</artifactId>
            <version>${rest-assured.version}</version>
        </dependency>
        <dependency>
            <groupId>io.rest-assured</groupId>
            <artifactId>json-schema-validator</artifactId>
            <version>${rest-assured.version}</version>
        </dependency>

        <!-- JUnit 5 -->
        <dependency>
            <groupId>org.junit.jupiter</groupId>
            <artifactId>junit-jupiter-api</artifactId>
            <version>${junit.version}</version>
        </dependency>
        <dependency>
            <groupId>org.junit.jupiter</groupId>
            <artifactId>junit-jupiter-engine</artifactId>
            <version>${junit.version}</version>
        </dependency>
        <dependency>
            <groupId>org.junit.platform</groupId>
            <artifactId>junit-platform-suite</artifactId>
            <version>1.10.0</version>
        </dependency>

        <!-- CSV Processing -->
        <dependency>
            <groupId>com.opencsv</groupId>
            <artifactId>opencsv</artifactId>
            <version>${opencsv.version}</version>
        </dependency>

        <!-- JSON Processing -->
        <dependency>
            <groupId>com.fasterxml.jackson.core</groupId>
            <artifactId>jackson-databind</artifactId>
            <version>${jackson.version}</version>
        </dependency>
        <dependency>
            <groupId>com.fasterxml.jackson.datatype</groupId>
            <artifactId>jackson-datatype-jsr310</artifactId>
            <version>${jackson.version}</version>
        </dependency>

        <!-- Lombok -->
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
            <version>${lombok.version}</version>
            <scope>provided</scope>
        </dependency>

        <!-- Logging -->
        <dependency>
            <groupId>org.slf4j</groupId>
            <artifactId>slf4j-api</artifactId>
            <version>${slf4j.version}</version>
        </dependency>
        <dependency>
            <groupId>ch.qos.logback</groupId>
            <artifactId>logback-classic</artifactId>
            <version>${logback.version}</version>
        </dependency>

        <!-- AssertJ for fluent assertions -->
        <dependency>
            <groupId>org.assertj</groupId>
            <artifactId>assertj-core</artifactId>
            <version>3.24.2</version>
        </dependency>

        <!-- Java Faker for test data generation -->
        <dependency>
            <groupId>com.github.javafaker</groupId>
            <artifactId>javafaker</artifactId>
            <version>1.0.2</version>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <!-- Maven Compiler Plugin -->
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-compiler-plugin</artifactId>
                <version>${maven-compiler-plugin.version}</version>
                <configuration>
                    <source>17</source>
                    <target>17</target>
                    <annotationProcessorPaths>
                        <path>
                            <groupId>org.projectlombok</groupId>
                            <artifactId>lombok</artifactId>
                            <version>${lombok.version}</version>
                        </path>
                    </annotationProcessorPaths>
                </configuration>
            </plugin>

            <!-- Maven Surefire Plugin (Unit Tests) -->
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-surefire-plugin</artifactId>
                <version>${maven-surefire-plugin.version}</version>
                <configuration>
                    <skip>true</skip>
                </configuration>
            </plugin>

            <!-- Maven Failsafe Plugin (Integration Tests) -->
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-failsafe-plugin</artifactId>
                <version>${maven-failsafe-plugin.version}</version>
                <configuration>
                    <includes>
                        <include>**/*Runner.java</include>
                    </includes>
                    <systemPropertyVariables>
                        <cucumber.filter.tags>@smoke or @regression</cucumber.filter.tags>
                    </systemPropertyVariables>
                </configuration>
                <executions>
                    <execution>
                        <goals>
                            <goal>integration-test</goal>
                            <goal>verify</goal>
                        </goals>
                    </execution>
                </executions>
            </plugin>

            <!-- Serenity Maven Plugin -->
            <plugin>
                <groupId>net.serenity-bdd.maven.plugins</groupId>
                <artifactId>serenity-maven-plugin</artifactId>
                <version>${serenity.version}</version>
                <executions>
                    <execution>
                        <id>serenity-reports</id>
                        <phase>post-integration-test</phase>
                        <goals>
                            <goal>aggregate</goal>
                        </goals>
                    </execution>
                </executions>
            </plugin>

            <!-- JaCoCo Maven Plugin (Code Coverage) -->
            <plugin>
                <groupId>org.jacoco</groupId>
                <artifactId>jacoco-maven-plugin</artifactId>
                <version>${jacoco-maven-plugin.version}</version>
                <executions>
                    <execution>
                        <id>prepare-agent</id>
                        <goals>
                            <goal>prepare-agent</goal>
                        </goals>
                    </execution>
                    <execution>
                        <id>report</id>
                        <phase>verify</phase>
                        <goals>
                            <goal>report</goal>
                        </goals>
                    </execution>
                </executions>
            </plugin>
        </plugins>
    </build>
</project>
```

### serenity.properties

```properties
# Serenity Configuration

# Report Generation
serenity.project.name=API Rastro Automation
serenity.test.root=com.rastro.automation
serenity.reports.show.step.details=true
serenity.take.screenshots=FOR_FAILURES
serenity.console.colors=true
serenity.logging=VERBOSE

# Report Customization
serenity.report.encoding=UTF-8
serenity.report.show.manual.tests=false
serenity.report.show.releases=true
serenity.report.exclude.tags=wip,skip

# REST Assured Configuration
restassured.baseuri=${BASE_URL}
restassured.port=8080
restassured.basepath=/api/v1

# Timeouts
serenity.timeout=10000
serenity.step.delay=0

# Feature Organization
serenity.reports.show.tag.menus=true
serenity.linked.tags=issue

# Screenshot Configuration
serenity.take.screenshots.for.tasks=AFTER_EACH_STEP
serenity.take.screenshots.for.interactions=FOR_FAILURES

# Reporting
serenity.report.accessibility=true
serenity.report.tagtypes=capability,feature
```

### sonar-project.properties

```properties
# SonarQube Configuration

# Project Information
sonar.projectKey=api-rastro-automation
sonar.projectName=API Rastro - Test Automation
sonar.projectVersion=1.0.0

# Source Configuration
sonar.sources=src/main/java
sonar.tests=src/test/java
sonar.java.binaries=target/classes
sonar.java.test.binaries=target/test-classes

# Coverage Configuration
sonar.coverage.jacoco.xmlReportPaths=target/site/jacoco/jacoco.xml
sonar.java.coveragePlugin=jacoco

# Exclusions
sonar.exclusions=**/models/**,**/config/**,**/runners/**
sonar.test.exclusions=**/runners/**

# Code Quality Rules
sonar.java.source=17
sonar.sourceEncoding=UTF-8

# Analysis Parameters
sonar.qualitygate.wait=true
sonar.scm.disabled=false
```

---

## 📊 Gestión de Datos de Prueba

### Estructura de CSV

#### users.csv

```csv
scenario,username,email,password,firstName,lastName,expectedStatus,description
happy_path_admin,admin_test,admin@test.com,Admin123!,Admin,User,201,Valid admin registration
happy_path_analyst,analyst_test,analyst@test.com,Analyst123!,Analyst,User,201,Valid analyst registration
invalid_email,test_user,invalid-email,Test123!,Test,User,400,Invalid email format
missing_password,test_user2,test2@test.com,,Test2,User,400,Missing password
weak_password,test_user3,test3@test.com,123,Test3,User,400,Weak password
duplicate_email,admin_test,admin@test.com,Admin123!,Admin,Duplicate,409,Duplicate email
sql_injection,'; DROP TABLE--,sql@test.com,Test123!,SQL,Injection,400,SQL injection attempt
xss_attack,<script>,xss@test.com,Test123!,XSS,Attack,400,XSS attack attempt
```

#### tracking.csv

```csv
scenario,trackingNumber,carrierCode,storeCode,recipientName,recipientAddress,status,expectedStatus,description
happy_path_create,TRK-2024-001,DHL,STORE-001,Juan Perez,Calle Principal 123,pending,201,Valid tracking creation
happy_path_update,TRK-2024-002,FEDEX,STORE-002,Maria Lopez,Avenida Central 456,in_transit,200,Valid status update
invalid_carrier,TRK-2024-003,INVALID,STORE-001,Test User,Test Address,pending,400,Invalid carrier code
missing_tracking,,,STORE-001,Test User,Test Address,pending,400,Missing tracking number
invalid_status,TRK-2024-004,DHL,STORE-001,Test User,Test Address,invalid_status,400,Invalid status value
non_existent_store,TRK-2024-005,DHL,STORE-999,Test User,Test Address,pending,404,Non-existent store
long_tracking_number,TRK-2024-VERY-LONG-TRACKING-NUMBER-EXCEEDS-LIMIT,DHL,STORE-001,Test,Test,pending,400,Tracking number too long
special_characters,TRK@#$%,DHL,STORE-001,Test User,Test Address,pending,400,Special characters in tracking
```

#### carriers.csv

```csv
scenario,code,name,trackingUrlPattern,isActive,expectedStatus,description
happy_path_create,DHL,DHL Express,https://www.dhl.com/track?id={tracking},true,201,Valid carrier creation
happy_path_update,FEDEX,FedEx,https://www.fedex.com/track?id={tracking},true,200,Valid carrier update
duplicate_code,DHL,DHL Duplicate,https://dhl.com/track,true,409,Duplicate carrier code
invalid_url,NEWCARRIER,New Carrier,not-a-valid-url,true,400,Invalid URL format
missing_code,,Test Carrier,https://test.com/track,true,400,Missing carrier code
inactive_carrier,INACTIVE,Inactive Carrier,https://inactive.com/track,false,201,Create inactive carrier
```

#### stores.csv

```csv
scenario,code,name,address,city,country,isActive,expectedStatus,description
happy_path_create,STORE-001,Store Central,Av. Principal 100,Madrid,Spain,true,201,Valid store creation
happy_path_update,STORE-002,Store Updated,Calle Nueva 200,Barcelona,Spain,true,200,Valid store update
duplicate_code,STORE-001,Duplicate Store,Test Address,Test City,Spain,true,409,Duplicate store code
missing_name,STORE-003,,Test Address,Test City,Spain,true,400,Missing store name
invalid_country,STORE-004,Test Store,Test Address,Test City,INVALID,true,400,Invalid country code
special_chars,STORE@#$,Test Store,Test Address,Test City,Spain,true,400,Special characters in code
```

#### invalid_data.csv

```csv
scenario,endpoint,field,value,expectedStatus,description
empty_string,/auth/login,username,,400,Empty username
null_value,/auth/login,password,null,400,Null password
sql_injection,/trackings,tracking_number,' OR '1'='1,400,SQL injection
xss_attack,/stores,name,<script>alert('XSS')</script>,400,XSS attack
buffer_overflow,/carriers,name,AAAA(repeat 10000 times),400,Buffer overflow attempt
unicode_chars,/stores,name,测试商店🏪,201,Unicode characters
negative_id,/users,-1,id,-1,400,Negative ID
zero_id,/trackings/0,id,0,404,Zero ID
max_int,/stores,id,2147483647,404,Maximum integer
```

---

## 🎯 Escenarios de Prueba

### Ejemplo: login.feature

```gherkin
# language: es
@authentication @login
Característica: Autenticación de usuarios en API Rastro
  Como usuario del sistema
  Quiero poder iniciar sesión con mis credenciales
  Para acceder a las funcionalidades protegidas de la API

  Antecedentes:
    Dado que la API está disponible en el ambiente de "dev"
    Y existen usuarios registrados en el sistema

  @smoke @happy-path
  Escenario: Login exitoso con credenciales válidas
    Dado que tengo credenciales válidas para el usuario "admin_test"
    Cuando envío una solicitud POST a "/auth/login" con las credenciales
    Entonces el código de respuesta debe ser 200
    Y el response debe contener un token de acceso válido
    Y el response debe contener un token de refresco válido
    Y el token debe contener la información del usuario
    Y guardo el token para futuras solicitudes

  @regression @happy-path
  Esquema del escenario: Login exitoso con diferentes roles
    Dado que tengo credenciales válidas para el rol "<role>"
    Cuando envío una solicitud POST a "/auth/login" con las credenciales
    Entonces el código de respuesta debe ser 200
    Y el token debe contener el rol "<role>"
    Y el usuario debe tener los permisos correspondientes al rol

    Ejemplos:
      | role    |
      | Admin   |
      | Analyst |
      | Viewer  |
      | Root    |

  @regression @non-happy-path
  Escenario: Login fallido con contraseña incorrecta
    Dado que tengo un usuario válido "admin_test"
    Y uso una contraseña incorrecta
    Cuando envío una solicitud POST a "/auth/login" con las credenciales
    Entonces el código de respuesta debe ser 401
    Y el mensaje de error debe ser "Invalid credentials"
    Y no debe retornar ningún token

  @regression @non-happy-path
  Esquema del escenario: Login fallido con datos inválidos
    Dado que tengo datos de login con "<field>" igual a "<value>"
    Cuando envío una solicitud POST a "/auth/login" con los datos
    Entonces el código de respuesta debe ser <status>
    Y el mensaje de error debe contener "<error_message>"

    Ejemplos:
      | field    | value                  | status | error_message        |
      | username | ""                     | 400    | username is required |
      | password | ""                     | 400    | password is required |
      | username | nonexistent@test.com   | 401    | Invalid credentials  |
      | username | ' OR '1'='1            | 400    | Invalid format       |
      | password | <script>alert()</script>| 400    | Invalid format       |

  @security @non-happy-path
  Escenario: Protección contra ataques de fuerza bruta
    Dado que tengo un usuario válido "admin_test"
    Cuando intento iniciar sesión 5 veces con contraseña incorrecta
    Entonces el código de respuesta debe ser 429
    Y el mensaje debe indicar "Too many attempts"
    Y la cuenta debe bloquearse temporalmente

  @security @non-happy-path
  Escenario: Login con cuenta desactivada
    Dado que tengo credenciales de un usuario desactivado
    Cuando envío una solicitud POST a "/auth/login" con las credenciales
    Entonces el código de respuesta debe ser 403
    Y el mensaje debe indicar "Account is inactive"
```

### Ejemplo: create_tracking.feature

```gherkin
# language: es
@tracking @create
Característica: Creación de registros de tracking
  Como usuario autenticado
  Quiero crear nuevos registros de tracking
  Para monitorear envíos de paquetes

  Antecedentes:
    Dado que estoy autenticado como "Admin"
    Y existen carriers y stores activos en el sistema

  @smoke @happy-path @csv-data
  Escenario: Crear tracking con datos válidos desde CSV
    Dado que cargo datos de tracking desde "tracking.csv" para el escenario "happy_path_create"
    Cuando envío una solicitud POST a "/trackings" con los datos
    Entonces el código de respuesta debe ser 201
    Y el response debe contener el ID del tracking creado
    Y el tracking debe tener el estado "pending"
    Y guardo el ID del tracking para verificaciones posteriores

  @regression @happy-path
  Esquema del escenario: Crear tracking con diferentes carriers
    Dado que tengo datos válidos de tracking para el carrier "<carrier>"
    Cuando envío una solicitud POST a "/trackings" con los datos
    Entonces el código de respuesta debe ser 201
    Y el tracking debe estar asociado al carrier "<carrier>"
    Y debo poder consultar el tracking creado

    Ejemplos:
      | carrier |
      | DHL     |
      | FEDEX   |
      | UPS     |
      | USPS    |

  @regression @non-happy-path @csv-data
  Esquema del escenario: Validación de campos requeridos
    Dado que cargo datos desde "tracking.csv" para el escenario "<scenario>"
    Cuando envío una solicitud POST a "/trackings" con los datos
    Entonces el código de respuesta debe ser <expected_status>
    Y el mensaje de error debe indicar el problema con "<field>"

    Ejemplos:
      | scenario                    | expected_status | field           |
      | missing_tracking            | 400             | tracking_number |
      | invalid_carrier             | 400             | carrier_code    |
      | non_existent_store          | 404             | store_code      |
      | long_tracking_number        | 400             | tracking_number |
      | special_characters          | 400             | tracking_number |

  @security @non-happy-path
  Escenario: Tracking duplicado debe ser rechazado
    Dado que existe un tracking con número "TRK-2024-001"
    Cuando intento crear otro tracking con el mismo número
    Entonces el código de respuesta debe ser 409
    Y el mensaje debe indicar "Tracking number already exists"

  @authorization @non-happy-path
  Escenario: Usuario sin permisos no puede crear tracking
    Dado que estoy autenticado como "Viewer"
    Y tengo datos válidos de tracking
    Cuando envío una solicitud POST a "/trackings" con los datos
    Entonces el código de respuesta debe ser 403
    Y el mensaje debe indicar permisos insuficientes
```

---

## 📈 Reportes y Evidencias

### Características de Serenity BDD

#### 1. Reportes Automáticos

- **Living Documentation**: Documentación actualizada automáticamente
- **Test Results Dashboard**: Vista general de resultados
- **Feature Coverage**: Cobertura por features
- **Tag Reports**: Organización por tags

#### 2. Captura de Evidencias

```java
// Automático en cada paso
@Step("Enviar solicitud POST a {0}")
public Response sendPostRequest(String endpoint, Object body) {
    Response response = given()
        .contentType(ContentType.JSON)
        .body(body)
        .when()
        .post(endpoint);

    // Serenity captura automáticamente:
    // - Request headers
    // - Request body
    // - Response headers
    // - Response body
    // - Response time

    return response;
}
```

#### 3. Screenshots de API Responses

```java
@Step("Verificar respuesta contiene {0}")
public void verifyResponseContains(String field) {
    // Serenity captura el JSON response como imagen
    Serenity.recordReportData()
        .withTitle("API Response")
        .andContents(response.asPrettyString());
}
```

#### 4. Reportes Personalizados

```java
@Step("Generar reporte de auditoría")
public void generateAuditReport() {
    Map<String, Object> auditData = new HashMap<>();
    auditData.put("timestamp", LocalDateTime.now());
    auditData.put("user", currentUser);
    auditData.put("action", lastAction);

    Serenity.recordReportData()
        .withTitle("Audit Trail")
        .asEvidence()
        .withContents(JsonUtils.toJson(auditData));
}
```

### Estructura de Reportes

```
target/site/serenity/
├── index.html                          # Dashboard principal
├── capabilities.html                   # Reportes por capabilities
├── features/                           # Reportes por features
│   ├── authentication/
│   │   ├── login.html
│   │   └── register.html
│   └── tracking/
│       └── create_tracking.html
├── tags/                              # Reportes por tags
│   ├── smoke.html
│   ├── regression.html
│   └── happy-path.html
├── requirements/                       # Trazabilidad de requisitos
├── coverage/                          # Cobertura de pruebas
└── evidence/                          # Evidencias capturadas
    ├── screenshots/
    ├── api-requests/
    └── api-responses/
```

### Métricas Incluidas

1. **Test Execution Metrics**

   - Total tests executed
   - Pass/Fail/Pending/Skipped
   - Execution time
   - Success rate percentage

2. **Coverage Metrics**

   - Feature coverage
   - Endpoint coverage
   - Scenario coverage
   - Requirements coverage

3. **Performance Metrics**

   - Average response time
   - Slowest endpoints
   - Failed response times
   - Performance trends

4. **Quality Metrics**
   - Defect density
   - Test stability
   - Flaky tests identification
   - Automation ROI

---

## 🔄 Integración CI/CD

### GitLab CI/CD (.gitlab-ci.yml)

```yaml
image: maven:3.8-openjdk-17

variables:
  MAVEN_OPTS: "-Dmaven.repo.local=.m2/repository"
  SONAR_USER_HOME: "${CI_PROJECT_DIR}/.sonar"
  GIT_DEPTH: "0"

stages:
  - build
  - test
  - quality
  - report
  - deploy

cache:
  paths:
    - .m2/repository/
    - .sonar/cache/

# Build Stage
build:
  stage: build
  script:
    - mvn clean compile
  artifacts:
    paths:
      - target/classes/
    expire_in: 1 hour

# Test Stages
smoke-tests:
  stage: test
  script:
    - mvn verify -Dcucumber.filter.tags="@smoke"
  artifacts:
    when: always
    paths:
      - target/site/serenity/
      - target/failsafe-reports/
    reports:
      junit: target/failsafe-reports/TEST-*.xml
  only:
    - merge_requests
    - develop
    - main

regression-tests:
  stage: test
  script:
    - mvn verify -Dcucumber.filter.tags="@regression"
  artifacts:
    when: always
    paths:
      - target/site/serenity/
      - target/failsafe-reports/
    reports:
      junit: target/failsafe-reports/TEST-*.xml
  only:
    - main
    - schedules

api-tests:
  stage: test
  script:
    - mvn verify -Dcucumber.filter.tags="not @skip"
  coverage: "/Total.*?([0-9]{1,3})%/"
  artifacts:
    when: always
    paths:
      - target/site/serenity/
      - target/failsafe-reports/
      - target/site/jacoco/
    reports:
      junit: target/failsafe-reports/TEST-*.xml
      coverage_report:
        coverage_format: jacoco
        path: target/site/jacoco/jacoco.xml

# Quality Stage
sonarqube-check:
  stage: quality
  dependencies:
    - api-tests
  script:
    - mvn sonar:sonar
      -Dsonar.projectKey=$SONAR_PROJECT_KEY
      -Dsonar.host.url=$SONAR_HOST_URL
      -Dsonar.login=$SONAR_TOKEN
  allow_failure: true
  only:
    - merge_requests
    - develop
    - main

code-quality:
  stage: quality
  script:
    - mvn checkstyle:check
    - mvn pmd:check
  allow_failure: true

# Report Stage
generate-report:
  stage: report
  dependencies:
    - api-tests
  script:
    - mvn serenity:aggregate
  artifacts:
    paths:
      - target/site/serenity/
    expire_in: 30 days
  when: always

publish-report:
  stage: report
  dependencies:
    - generate-report
  script:
    - echo "Publishing Serenity reports..."
    - mkdir -p public
    - cp -r target/site/serenity/* public/
  artifacts:
    paths:
      - public
    expire_in: 30 days
  only:
    - main

# Deploy Stage (Optional)
deploy-reports-to-s3:
  stage: deploy
  dependencies:
    - publish-report
  script:
    - apt-get update && apt-get install -y awscli
    - aws s3 sync public/ s3://$S3_BUCKET/reports/$CI_COMMIT_REF_NAME/
  only:
    - main
  when: manual
```

### Jenkins Pipeline (Jenkinsfile)

```groovy
pipeline {
    agent {
        docker {
            image 'maven:3.8-openjdk-17'
            args '-v $HOME/.m2:/root/.m2'
        }
    }

    environment {
        SONAR_HOST_URL = credentials('sonar-host-url')
        SONAR_TOKEN = credentials('sonar-token')
        BASE_URL = 'http://api-rastro:8080'
    }

    options {
        buildDiscarder(logRotator(numToKeepStr: '10'))
        timeout(time: 30, unit: 'MINUTES')
        timestamps()
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
                script {
                    env.GIT_COMMIT_SHORT = sh(
                        script: "git rev-parse --short HEAD",
                        returnStdout: true
                    ).trim()
                }
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean compile'
            }
        }

        stage('Smoke Tests') {
            when {
                anyOf {
                    branch 'develop'
                    branch 'main'
                    changeRequest()
                }
            }
            steps {
                sh 'mvn verify -Dcucumber.filter.tags="@smoke"'
            }
            post {
                always {
                    junit 'target/failsafe-reports/TEST-*.xml'
                }
            }
        }

        stage('Regression Tests') {
            when {
                anyOf {
                    branch 'main'
                    expression { return env.RUN_FULL_SUITE == 'true' }
                }
            }
            steps {
                sh 'mvn verify -Dcucumber.filter.tags="@regression"'
            }
            post {
                always {
                    junit 'target/failsafe-reports/TEST-*.xml'
                }
            }
        }

        stage('Full Test Suite') {
            steps {
                sh 'mvn verify -Dcucumber.filter.tags="not @skip"'
            }
            post {
                always {
                    junit 'target/failsafe-reports/TEST-*.xml'
                }
            }
        }

        stage('Code Quality') {
            parallel {
                stage('SonarQube Analysis') {
                    steps {
                        withSonarQubeEnv('SonarQube') {
                            sh '''
                                mvn sonar:sonar \
                                    -Dsonar.projectKey=api-rastro-automation \
                                    -Dsonar.host.url=${SONAR_HOST_URL} \
                                    -Dsonar.login=${SONAR_TOKEN}
                            '''
                        }
                    }
                }

                stage('Quality Gate') {
                    steps {
                        timeout(time: 5, unit: 'MINUTES') {
                            waitForQualityGate abortPipeline: true
                        }
                    }
                }
            }
        }

        stage('Generate Reports') {
            steps {
                sh 'mvn serenity:aggregate'
            }
            post {
                always {
                    publishHTML([
                        allowMissing: false,
                        alwaysLinkToLastBuild: true,
                        keepAll: true,
                        reportDir: 'target/site/serenity',
                        reportFiles: 'index.html',
                        reportName: 'Serenity Report',
                        reportTitles: 'API Rastro Test Report'
                    ])
                }
            }
        }

        stage('Archive Artifacts') {
            steps {
                archiveArtifacts artifacts: '''
                    target/site/serenity/**/*,
                    target/failsafe-reports/**/*,
                    target/site/jacoco/**/*
                ''', fingerprint: true
            }
        }
    }

    post {
        always {
            cleanWs()
        }
        success {
            echo 'Pipeline completed successfully!'
            // Notification logic here
        }
        failure {
            echo 'Pipeline failed!'
            // Notification logic here
        }
    }
}
```

### GitHub Actions (.github/workflows/api-tests.yml)

```yaml
name: API Test Automation

on:
  push:
    branches: [main, develop]
  pull_request:
    branches: [main, develop]
  schedule:
    - cron: "0 2 * * *" # Daily at 2 AM
  workflow_dispatch:

jobs:
  smoke-tests:
    runs-on: ubuntu-latest

    steps:
      - uses: actions/checkout@v3

      - name: Set up JDK 17
        uses: actions/setup-java@v3
        with:
          java-version: "17"
          distribution: "temurin"
          cache: maven

      - name: Run Smoke Tests
        run: mvn verify -Dcucumber.filter.tags="@smoke"
        env:
          BASE_URL: ${{ secrets.API_BASE_URL }}

      - name: Upload Test Results
        if: always()
        uses: actions/upload-artifact@v3
        with:
          name: smoke-test-results
          path: target/failsafe-reports/

  regression-tests:
    runs-on: ubuntu-latest
    if: github.ref == 'refs/heads/main'

    steps:
      - uses: actions/checkout@v3

      - name: Set up JDK 17
        uses: actions/setup-java@v3
        with:
          java-version: "17"
          distribution: "temurin"
          cache: maven

      - name: Run Regression Tests
        run: mvn verify -Dcucumber.filter.tags="@regression"
        env:
          BASE_URL: ${{ secrets.API_BASE_URL }}

      - name: Generate Serenity Report
        if: always()
        run: mvn serenity:aggregate

      - name: Upload Serenity Report
        if: always()
        uses: actions/upload-artifact@v3
        with:
          name: serenity-report
          path: target/site/serenity/

      - name: Deploy Report to GitHub Pages
        if: always() && github.ref == 'refs/heads/main'
        uses: peaceiris/actions-gh-pages@v3
        with:
          github_token: ${{ secrets.GITHUB_TOKEN }}
          publish_dir: ./target/site/serenity
          destination_dir: reports/${{ github.run_number }}

  sonarqube:
    runs-on: ubuntu-latest
    needs: [smoke-tests, regression-tests]

    steps:
      - uses: actions/checkout@v3
        with:
          fetch-depth: 0

      - name: Set up JDK 17
        uses: actions/setup-java@v3
        with:
          java-version: "17"
          distribution: "temurin"
          cache: maven

      - name: Cache SonarQube packages
        uses: actions/cache@v3
        with:
          path: ~/.sonar/cache
          key: ${{ runner.os }}-sonar

      - name: Run Tests with Coverage
        run: mvn verify

      - name: SonarQube Scan
        run: |
          mvn sonar:sonar \
            -Dsonar.projectKey=api-rastro-automation \
            -Dsonar.host.url=${{ secrets.SONAR_HOST_URL }} \
            -Dsonar.login=${{ secrets.SONAR_TOKEN }}
```

---

## 🔍 SonarQube

### Configuración y Reglas de Calidad

#### Quality Gate Personalizado

```yaml
# Quality Gate: API Automation Standards

Conditions:
  - Coverage: > 80%
  - Duplicated Lines: < 3%
  - Maintainability Rating: A
  - Reliability Rating: A
  - Security Rating: A
  - Code Smells: < 10
  - Bugs: = 0
  - Vulnerabilities: = 0
  - Security Hotspots Reviewed: 100%
```

#### Métricas Monitoreadas

1. **Code Coverage**

   - Line Coverage: 80%+
   - Branch Coverage: 75%+
   - Condition Coverage: 70%+

2. **Code Duplication**

   - Duplicated Lines: < 3%
   - Duplicated Blocks: < 5

3. **Complexity**

   - Cyclomatic Complexity: < 10 per method
   - Cognitive Complexity: < 15 per method

4. **Maintainability**

   - Technical Debt Ratio: < 5%
   - Code Smells: Minimize
   - SQALE Rating: A

5. **Reliability**

   - Bugs: 0
   - Reliability Rating: A

6. **Security**
   - Vulnerabilities: 0
   - Security Hotspots: All reviewed
   - Security Rating: A

### Integración con Pipeline

```bash
# Ejecutar análisis local
mvn clean verify sonar:sonar \
  -Dsonar.projectKey=api-rastro-automation \
  -Dsonar.host.url=http://localhost:9000 \
  -Dsonar.login=your_token_here

# Ver resultados
open http://localhost:9000/dashboard?id=api-rastro-automation
```

---

## 🛠 Guía de Mantenimiento

### Principios de Mantenibilidad

#### 1. DRY (Don't Repeat Yourself)

```java
// ❌ INCORRECTO
public void createUser() {
    given().contentType(ContentType.JSON)
           .header("Authorization", token)
           .body(user)
           .post("/users");
}

public void createStore() {
    given().contentType(ContentType.JSON)
           .header("Authorization", token)
           .body(store)
           .post("/stores");
}

// ✅ CORRECTO
public Response createResource(String endpoint, Object body) {
    return given()
        .contentType(ContentType.JSON)
        .header("Authorization", token)
        .body(body)
        .post(endpoint);
}
```

#### 2. Single Responsibility

```java
// ✅ CORRECTO - Cada clase una responsabilidad
public class AuthService {
    public Response login(LoginRequest request) { }
    public Response logout() { }
    public Response refreshToken() { }
}

public class UserService {
    public Response getUsers() { }
    public Response createUser(UserRequest request) { }
}
```

#### 3. Interface Segregation

```java
// ✅ CORRECTO - Interfaces específicas
public interface IAuthService {
    Response login(LoginRequest request);
    Response logout();
}

public interface IUserService {
    Response getUsers();
    Response createUser(UserRequest request);
}
```

### Estrategias de Escalabilidad

#### 1. Agregar Nuevos Endpoints

```java
// Paso 1: Crear modelo de request/response
@Data
@Builder
public class NewResourceRequest {
    private String field1;
    private String field2;
}

// Paso 2: Crear servicio
public class NewResourceService extends BaseApiService {
    @Step("Create new resource")
    public Response createResource(NewResourceRequest request) {
        return post("/new-resources", request);
    }
}

// Paso 3: Crear steps de Cucumber
public class NewResourceSteps {
    @Given("I have valid new resource data")
    public void setupResourceData() { }

    @When("I create a new resource")
    public void createResource() { }
}

// Paso 4: Crear feature file
# newresource.feature
```

#### 2. Agregar Nuevos Escenarios

```gherkin
# Agregar al feature existente
@new-scenario @regression
Escenario: Nuevo caso de prueba
  Dado que tengo los datos necesarios
  Cuando ejecuto la acción
  Entonces verifico el resultado
```

#### 3. Agregar Nuevos Datos CSV

```csv
# Agregar nueva fila en CSV existente
new_scenario,data1,data2,data3,201,Description
```

### Convenciones de Código

#### Nombres de Clases

```
Services: *Service.java
Models: Request/*Request.java, Response/*Response.java
Steps: *Steps.java
Utils: *Utils.java, *Helper.java
```

#### Nombres de Métodos

```java
// Services
public Response getResource()
public Response createResource()
public Response updateResource()
public Response deleteResource()

// Steps
@Given("condition")
@When("action")
@Then("assertion")
```

#### Tags de Cucumber

```
@smoke - Pruebas críticas
@regression - Suite completa
@happy-path - Casos positivos
@non-happy-path - Casos negativos
@security - Pruebas de seguridad
@performance - Pruebas de rendimiento
@skip - Escenarios deshabilitados
@wip - Work in progress
```

### Checklist de Nuevas Pruebas

- [ ] Modelo de request creado
- [ ] Modelo de response creado
- [ ] Servicio implementado
- [ ] Step definitions creados
- [ ] Feature file documentado
- [ ] Datos CSV agregados
- [ ] Happy path cubierto
- [ ] Non-happy path cubierto
- [ ] Validaciones implementadas
- [ ] Código revisado (SOLID)
- [ ] Pruebas ejecutadas localmente
- [ ] Documentación actualizada

---

## 📚 Comandos Útiles

### Ejecución de Pruebas

```bash
# Ejecutar todas las pruebas
mvn clean verify

# Ejecutar solo smoke tests
mvn verify -Dcucumber.filter.tags="@smoke"

# Ejecutar solo regression tests
mvn verify -Dcucumber.filter.tags="@regression"

# Ejecutar pruebas de un módulo específico
mvn verify -Dcucumber.filter.tags="@authentication"

# Ejecutar pruebas excluyendo algunas
mvn verify -Dcucumber.filter.tags="not @skip and not @wip"

# Ejecutar en paralelo
mvn verify -Dcucumber.execution.parallel.enabled=true

# Generar reportes sin ejecutar pruebas
mvn serenity:aggregate

# Limpiar y compilar
mvn clean compile

# Ver reporte en navegador
open target/site/serenity/index.html
```

### Variables de Entorno

```bash
# Configurar ambiente
export ENV=dev
export BASE_URL=http://localhost:8080
export API_TIMEOUT=30000

# Ejecutar con variables
BASE_URL=https://staging.api.com mvn verify
```

### SonarQube

```bash
# Iniciar SonarQube (Docker)
docker run -d --name sonarqube -p 9000:9000 sonarqube:latest

# Ejecutar análisis
mvn clean verify sonar:sonar

# Ver resultados
open http://localhost:9000
```

---

## 📞 Soporte y Recursos

### Documentación

- [REST Assured](https://rest-assured.io/)
- [Cucumber](https://cucumber.io/docs/cucumber/)
- [Serenity BDD](https://serenity-bdd.info/)
- [Maven](https://maven.apache.org/guides/)
- [SonarQube](https://docs.sonarqube.org/)

### Contacto

- **Equipo QA**: qa-team@rastro.com
- **Slack Channel**: #api-automation
- **Wiki**: https://wiki.rastro.com/qa/automation

---

## 📝 Changelog

### v1.0.0 (2024-12-14)

- ✅ Configuración inicial del framework
- ✅ Implementación de arquitectura SOLID
- ✅ Integración con Serenity BDD
- ✅ Data-driven testing con CSV
- ✅ Pipeline CI/CD completo
- ✅ Integración con SonarQube
- ✅ Documentación completa

---

## 📄 Licencia

Este framework es de uso interno para el proyecto API Rastro.

---

**Última actualización**: 14 de Diciembre, 2025  
**Versión**: 1.0.0  
**Mantenedor**: Equipo QA Automation
