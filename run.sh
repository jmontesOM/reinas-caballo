
#!/bin/bash

set -e

# Directorio raíz del proyecto
PROJECT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

SRC_DIR="$PROJECT_DIR/src"
BUILD_DIR="$PROJECT_DIR/.build"
JAR_FILE="$PROJECT_DIR/reinasCaballo.jar"

# Comprobar que existe el proyecto
if [ ! -d "$SRC_DIR" ]; then
    echo "Error: no se encuentra la carpeta src"
    exit 1
fi

# Obtener la clase principal del JAR original
if [ ! -f "$JAR_FILE" ]; then
    echo "Error: primero exporta el JAR desde Eclipse"
    exit 1
fi

MAIN_CLASS=$(unzip -p "$JAR_FILE" META-INF/MANIFEST.MF |
    tr -d '\r' |
    awk -F': ' '$1 == "Main-Class" {print $2; exit}')

if [ -z "$MAIN_CLASS" ]; then
    echo "Error: no se ha encontrado Main-Class en el manifest"
    exit 1
fi

# Buscar todos los archivos Java
mapfile -d '' SOURCES < <(find "$SRC_DIR" -name "*.java" -print0)

if [ ${#SOURCES[@]} -eq 0 ]; then
    echo "Error: no se han encontrado archivos Java"
    exit 1
fi

# Limpiar compilación anterior
rm -rf "$BUILD_DIR"
mkdir -p "$BUILD_DIR"

echo "Compilando proyecto..."

# Compilar todos los fuentes
javac -encoding UTF-8 -d "$BUILD_DIR" "${SOURCES[@]}"

echo "Generando JAR..."

# Crear el JAR con la clase principal
jar --create \
    --file "$JAR_FILE" \
    --main-class "$MAIN_CLASS" \
    -C "$BUILD_DIR" .

echo "Compilación completada."
echo "Ejecutando programa..."
echo "-----------------------------"

# Ejecutar pasando todos los argumentos recibidos
java -jar "$JAR_FILE" "$@"
