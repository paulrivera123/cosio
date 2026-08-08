# calculadora-spring

Proyecto ejemplo con pruebas BDD (Cucumber) y unitarias (JUnit + Mockito).

## Contenido
- Código fuente: `src/main/java`
- Pruebas: `src/test/java`
- Features Cucumber: `src/test/resources` (.feature)
- Build: Maven (`pom.xml`)
- Contenerización: `Dockerfile`, `docker-compose.yml`

## Prerrequisitos
- Java 21 (JDK)
- Git
- Docker y Docker Compose
- VS Code (opcional)

## Clonar el repositorio
En la máquina local, clona el repo (reemplaza la URL por la del repo que compartas):

```bash
git clone https://github.com/TU_USUARIO/TU_REPO.git
cd TU_REPO
```

## Comprobaciones rápidas
En la raíz del proyecto verifica Java y Maven (o usa el wrapper):

```bash
java -version
./mvnw -v   # Linux / macOS
.\mvnw.cmd -v  # Windows PowerShell
```

Ejecuta un build rápido para comprobar dependencias:

```bash
# Linux / macOS
./mvnw -q -DskipTests=true package

# Windows PowerShell
.\mvnw.cmd -q -DskipTests=true package
```

## Ejecutar pruebas localmente (sin Docker)
Para ejecutar todas las pruebas con Maven:

```bash
# Linux / macOS
./mvnw test

# Windows PowerShell
.\mvnw.cmd test
```

Para ejecutar un runner específico de Cucumber (por ejemplo `RunDescuentoCucumberTest`):

```bash
# Linux / macOS
./mvnw -Dtest=RunDescuentoCucumberTest test

# Windows PowerShell
.\mvnw.cmd -Dtest=RunDescuentoCucumberTest test
```

## Ejecutar con Docker (recomendado para entornos reproducibles)
1. Construir la imagen y levantar el servicio:

```bash
docker compose build
docker compose up -d
```

2. Verificar contenedor en ejecución:

```bash
docker ps
```

3. Ejecutar pruebas dentro del contenedor:

```bash
# Ejecutar todas las pruebas
docker compose exec app ./mvnw test

# Ejecutar un runner de Cucumber específico
docker compose exec app ./mvnw -Dtest=RunDescuentoCucumberTest test
```

> Si la imagen/container usa un usuario distinto o el wrapper no funciona por permisos, abre un shell:

```bash
docker compose exec app sh
# dentro del contenedor
./mvnw test
```

## Subir cambios a GitHub (pasos resumidos)
Si creaste o modificaste código y quieres subirlo:

```bash
git add .
git commit -m "Tu mensaje"
# conecta remoto (solo la primera vez)
git branch -M main
git remote add origin https://github.com/TU_USUARIO/TU_REPO.git
git push -u origin main
```

Si Git te solicita identidad antes del commit, configúrala:

```bash
# global (recomendado)
git config --global user.email "tu@correo.com"
git config --global user.name "Tu Nombre"

# solo en este repositorio (opcional)
git config user.email "tu@correo.com"
git config user.name "Tu Nombre"
```

Si hay advertencias CRLF/LF en Windows, puedes ajustar:

```bash
git config --global core.autocrlf true
```

## Problemas comunes
- `./mvnw` no ejecuta en Windows: usa `.\mvnw.cmd` en PowerShell.
- Error de permisos en `mvnw`: `chmod +x mvnw` en Linux/macOS antes de usar.
- Si `docker compose up` falla, revisa logs con `docker compose logs`.

## Nota sobre BDD y pruebas
- Los valores de los escenarios (por ejemplo el `promedio`) vienen del archivo `.feature`.
- Los `steps` en `src/test/java` traducen esas frases a código Java; los `Then` que se ejecutan dependen del texto del scenario.

---
Si quieres, puedo automáticamente crear este `README.md` en la raíz del proyecto y hacer un commit inicial por ti (necesitaré que confirmes la URL del repo remoto si quieres que empuje los cambios).