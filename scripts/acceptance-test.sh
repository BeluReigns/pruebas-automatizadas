#!/bin/bash
set -e

# Imagen que se probará (por defecto, la versión estable)
IMAGEN=${1:-calculadora:stable}

echo "Ejecutando pruebas de aceptación sobre $IMAGEN..."

# Prueba de suma
resultado=$(docker run --rm "$IMAGEN" sumar 5 3)

if [ "$resultado" = "Resultado: 8" ]; then
    echo "Suma: prueba exitosa"
else
    echo "Suma: prueba fallida"
    exit 1
fi

# Prueba de resta
resultado=$(docker run --rm "$IMAGEN" restar 10 4)

if [ "$resultado" = "Resultado: 6" ]; then
    echo "Resta: prueba exitosa"
else
    echo "Resta: prueba fallida"
    exit 1
fi

echo "Todas las pruebas de aceptación fueron exitosas."
