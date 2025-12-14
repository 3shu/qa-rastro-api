# 🔧 Instalación de Requisitos Previos

## macOS

### 1. Instalar Homebrew (si no lo tienes)

```bash
/bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"
```

### 2. Instalar Java 17

```bash
# Instalar OpenJDK 17
brew install openjdk@17

# Configurar JAVA_HOME
echo 'export PATH="/opt/homebrew/opt/openjdk@17/bin:$PATH"' >> ~/.zshrc
echo 'export JAVA_HOME=$(/usr/libexec/java_home -v 17)' >> ~/.zshrc

# Recargar configuración
source ~/.zshrc

# Verificar instalación
java -version
# Debería mostrar: openjdk version "17.x.x"
```

### 3. Instalar Maven

```bash
# Instalar Maven
brew install maven

# Verificar instalación
mvn -version
# Debería mostrar: Apache Maven 3.x.x
```

### 4. Verificar Git (ya instalado generalmente)

```bash
git --version
```

---

## Verificación de Instalación

Una vez instalado todo, ejecutar:

```bash
# Navegar al proyecto
cd /Users/3shu/apps/qa-automation/qa-ratro-api

# Compilar el proyecto
mvn clean compile

# Deberías ver al final:
# [INFO] BUILD SUCCESS
# [INFO] ------------------------------------------------------------------------
```

---

## Alternativa: Usar Docker (Si prefieres no instalar localmente)

### Crear archivo docker-compose.yml en la raíz del proyecto:

```yaml
version: "3.8"

services:
  maven:
    image: maven:3.8-openjdk-17
    volumes:
      - .:/project
      - ~/.m2:/root/.m2
    working_dir: /project
    command: tail -f /dev/null
```

### Ejecutar comandos dentro del contenedor:

```bash
# Iniciar contenedor
docker-compose up -d

# Entrar al contenedor
docker-compose exec maven bash

# Compilar
mvn clean compile

# Ejecutar pruebas
mvn verify -Dcucumber.filter.tags="@smoke"
```

---

## Problemas Comunes

### Error: "command not found: brew"

```bash
# Instalar Homebrew primero
/bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"
```

### Error: "JAVA_HOME not set"

```bash
# Configurar manualmente
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
echo 'export JAVA_HOME=$(/usr/libexec/java_home -v 17)' >> ~/.zshrc
```

### Error: "Maven not found after installation"

```bash
# Recargar shell
source ~/.zshrc

# O cerrar y abrir nueva terminal
```

---

## Próximos Pasos Después de la Instalación

1. Compilar el proyecto:

```bash
cd /Users/3shu/apps/qa-automation/qa-ratro-api
mvn clean compile
```

2. Ejecutar las pruebas:

```bash
# Opción 1: Script interactivo
./run-tests.sh

# Opción 2: Comando directo
mvn verify -Dcucumber.filter.tags="@smoke"
```

3. Ver reportes:

```bash
open target/site/serenity/index.html
```

---

## Tiempo Estimado de Instalación

- Homebrew: 5-10 minutos
- Java: 2-5 minutos
- Maven: 1-2 minutos
- Primera compilación: 3-5 minutos (descarga dependencias)

**Total: ~15-25 minutos**
