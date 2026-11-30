# Automatización de pruebas y pipelines CI/CD

Proyecto académico desarrollado para la asignatura **Automatización de Pruebas** de IPLACEX. Se utiliza una calculadora de suma y resta para demostrar pruebas automatizadas, integración continua, despliegue de prueba con Docker y recuperación ante fallos.

## Tecnologías

- **Java 21** y **Maven**: aplicación, compilación y gestión de dependencias.
- **JUnit 5 y Cucumber**: pruebas unitarias y escenarios BDD.
- **Maven Surefire y Failsafe**: ejecución de pruebas generales y de integración, respectivamente.
- **Git y GitHub**: control de versiones.
- **GitHub Actions**: pipelines CI y CD.
- **Docker**: ejecución de la aplicación y simulación de despliegue y rollback.

## Actividad 1. Git y Maven

El proyecto está versionado en [GitHub](https://github.com/BeluReigns/pruebas-automatizadas) y utiliza una estrategia simple de ramas:

- `main`: versión base del proyecto.
- `feature/examen-final`: desarrollo de los cambios del examen, sin modificar directamente `main`.

La intención es revisar los cambios antes de integrarlos a `main`. El archivo `pom.xml` incluye las dependencias y los plugins necesarios para ejecutar las pruebas.

## Actividad 2. Pruebas automatizadas e integración continua

Se implementaron las siguientes pruebas:

| Tipo | Archivo | Cantidad |
| --- | --- | ---: |
| Unitarias (JUnit) | `CalculadoraTest.java` | 2 |
| Escenarios BDD (Cucumber) | `RunCucumberTest.java` | 5 |
| Integración (JUnit + Failsafe) | `ServicioCalculadoraIT.java` | 3 |
| **Total** | | **10** |

Las pruebas de integración comprueban la colaboración entre `ServicioCalculadora` y `Calculadora`. No involucran una base de datos ni servicios externos.

Para ejecutarlas localmente, con **Java 21 y Maven 3.9.x** instalados:

```bash
mvn clean verify
```

Para generar el reporte HTML de Surefire:

```bash
mvn surefire-report:report-only
```

El reporte se guarda en `target/site/surefire-report.html`.

El workflow [`.github/workflows/ci.yml`](.github/workflows/ci.yml) se ejecuta en eventos `push` y `pull_request`. Compila, ejecuta las pruebas mediante `mvn clean verify` y publica reportes en GitHub Actions.

## Actividad 3. Despliegue de prueba y rollback

La aplicación puede ejecutarse desde la terminal, por ejemplo:

```bash
mvn clean package
java -cp target/pruebas-automatizadas-1.0-SNAPSHOT.jar cl.iplacex.App sumar 5 3
```

Resultado esperado: `Resultado: 8`.

### Ejecución con Docker

El `Dockerfile` original permite ejecutar pruebas con Maven dentro de Docker:

```bash
docker build -t pruebas-automatizadas .
docker run --rm pruebas-automatizadas
```

Para construir y ejecutar la **aplicación** se utiliza `Dockerfile.deploy`:

```bash
docker build -f Dockerfile.deploy -t calculadora:v1 .
docker run --rm calculadora:v1 sumar 5 3
```

### Pruebas de aceptación y recuperación

El script `scripts/acceptance-test.sh` ejecuta la calculadora en Docker y verifica los resultados esperados de una **suma y una resta**. Se puede utilizar así:

```bash
bash scripts/acceptance-test.sh calculadora:v1
```

El script `scripts/deploy.sh` utiliza tres etiquetas de imagen:

- `calculadora:stable`: versión estable conocida.
- `calculadora:candidate`: versión que se intenta desplegar.
- `calculadora:deployed`: referencia a la versión desplegada en la simulación.

Si las pruebas de aceptación fallan, el script vuelve a apuntar `deployed` a `stable` y verifica la versión restaurada. El despliegue fallido devuelve un código de error incluso si el rollback se completa.

El archivo `Dockerfile.fail` permite crear **intencionalmente** una imagen defectuosa para demostrar este comportamiento, sin modificar el código de la calculadora.

El workflow [`.github/workflows/deploy.yml`](.github/workflows/deploy.yml) compila, ejecuta las pruebas, construye la imagen Docker y realiza el despliegue de prueba con validaciones de aceptación. Está configurado para activarse con cambios en `feature/examen-final` y contempla ejecución manual.

**Alcance:** la calculadora es una aplicación de consola. El despliegue y el rollback se simulan mediante etiquetas Docker; no se reemplaza un servicio web activo ni se publica una aplicación en producción. La ejecución automatizada de GitHub Actions valida el despliegue exitoso; el escenario de fallo y rollback se comprobó localmente.

## Resultados y evidencias

- **Ejecución local de Maven:** 10 pruebas exitosas, sin fallos ni errores.
- **Pipeline CI:** ejecución exitosa en GitHub Actions.
- **Pipeline CD:** compilación, construcción Docker y pruebas de aceptación exitosas en GitHub Actions.
- **Rollback local:** se detectó el fallo de una imagen candidata y se restauró la versión estable; una nueva suma devolvió `Resultado: 8`.

Las capturas de estas ejecuciones se adjuntan en la entrega del examen. Los registros de los workflows pueden consultarse en la pestaña [Actions](https://github.com/BeluReigns/pruebas-automatizadas/actions) del repositorio.

## Autora

Belén Ulloa — Ingeniería Informática, IPLACEX.
