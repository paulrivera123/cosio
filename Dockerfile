FROM eclipse-temurin:21-jdk-alpine
# Instalar bash para facilitar la ejecución de scripts
RUN apk add --no-cache bash
WORKDIR /app
# Copiamos todo el proyecto al contenedor
COPY . .
# Damos permisos de ejecución al wrapper de Maven
RUN chmod +x mvnw