#!/bin/bash
set -e

STABLE="calculadora:stable"
CANDIDATE="calculadora:candidate"
DEPLOYED="calculadora:deployed"

echo "Iniciando despliegue..."

# Comprobar que existen las imágenes necesarias
docker image inspect "$STABLE" > /dev/null
docker image inspect "$CANDIDATE" > /dev/null

# Desplegar la nueva versión
docker tag "$CANDIDATE" "$DEPLOYED"
echo "Versión candidata desplegada."

# Verificar la versión desplegada
if bash scripts/acceptance-test.sh "$DEPLOYED"; then
    echo "Despliegue exitoso."
else
    echo "Fallaron las pruebas de aceptación."
    echo "Ejecutando rollback..."

    # Restaurar la última versión estable
    docker tag "$STABLE" "$DEPLOYED"

    echo "Verificando versión restaurada..."
    bash scripts/acceptance-test.sh "$DEPLOYED"

    echo "Rollback completado."
    exit 1
fi
