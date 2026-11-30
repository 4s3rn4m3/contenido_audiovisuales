# Gestor de Contenido Audiovisual

Aplicación de consola desarrollada en Java para registrar y consultar películas, series de televisión, documentales, actores e investigadores. Incluye persistencia CSV, una organización MVC, contratos de repositorio y pruebas unitarias con JUnit 5.

## Requisitos

- JDK 11 o superior.
- Maven 3.8 o superior para ejecutar las pruebas JUnit.

## Clonar el repositorio

```bash
git clone https://github.com/4s3rn4m3/contenido_audiovisuales.git
cd contenido_audiovisuales
```

## Ejecutar la aplicación

Con Maven:

```bash
mvn clean compile
java -cp target/classes main.Main
```

También se puede compilar directamente con el JDK:

```bash
mkdir -p build
javac -encoding UTF-8 -d build $(find src -name '*.java')
java -cp build main.Main
```

El menú permite listar contenidos, registrar películas, series y documentales, administrar actores/investigadores, guardar y salir.

## Ejecutar las pruebas

```bash
mvn test
```

Las pruebas JUnit 5 están en `test/tests/` y cubren el formato CSV, persistencia y recuperación de contenidos/recursos, relaciones, temporadas, archivos inexistentes y datos inválidos.

## Estructura del proyecto

```text
contenido_audiovisuales/
├── src/
│   ├── main/Main.java
│   ├── controller/AudiovisualController.java
│   ├── view/AudiovisualView.java
│   ├── model/
│   │   ├── AudiovisualContent.java
│   │   ├── resource/ (Actor, Researcher, Season, Place, ...)
│   │   └── typecontent/ (Movie, Serie, Documentary, ...)
│   └── repository/ (interfaces e implementaciones CSV)
├── test/tests/ (pruebas JUnit 5)
├── data/ (CSV creados al guardar)
├── docs/ (diagrama UML y arquitectura)
├── pom.xml
└── README.md
```

## Manejo de archivos CSV

La aplicación crea la carpeta `data/` automáticamente al guardar. Los archivos principales son:

| Archivo | Contenido |
|---|---|
| `contenidos.csv` | Datos generales y tipo de contenido |
| `actores.csv` | Catálogo de actores |
| `investigadores.csv` | Catálogo de investigadores |
| `contenido_actores.csv` | Actores relacionados con películas/series |
| `contenido_investigadores.csv` | Investigadores relacionados con documentales |
| `temporadas.csv` | Temporadas y episodios de cada serie |
| `sesiones_visualizacion.csv` | Sesiones de visualización de transmisiones |

Los datos se guardan en UTF-8. El lector detecta filas con columnas incorrectas y comunica errores de conversión en vez de ocultarlos.

## Arquitectura y principios de diseño

El proyecto aplica MVC: `model/` contiene las entidades de negocio, `view/` presenta e ingresa información por consola y `controller/` coordina ambas capas. Los repositorios se definen mediante interfaces para evitar acoplar el controlador a CSV.

- **SRP**: cada clase de vista, controlador, persistencia y formato tiene una función delimitada.
- **OCP**: las implementaciones de repositorio pueden ampliarse o reemplazarse mediante las interfaces.
- **LSP**: las subclases concretas pueden utilizarse como `AudiovisualContent`.
- **ISP**: se separan los contratos del catálogo audiovisual y de recursos.
- **DIP**: el controlador recibe las abstracciones de persistencia mediante el constructor.

## Diagrama de clases

![Diagrama UML](docs/diagrama_clases.png)

El fuente editable del diagrama está en `docs/diagrama_clases.dot`; la explicación de la arquitectura está en `docs/arquitectura.md`.

## Cambios incluidos en la Unidad 4

1. **Archivos**: lectura y escritura CSV de contenidos, actores, investigadores, temporadas y sesiones asociadas.
2. **Código limpio**: métodos de persistencia y presentación separados, utilidades CSV reutilizables, copias defensivas de listas en las entidades principales y nombres de métodos más claros en las clases refactorizadas.
3. **SOLID**: responsabilidades separadas y dependencia de contratos para persistencia.
4. **MVC**: menú y representación por consola en la vista, coordinación en el controlador y clases de dominio en el modelo.
5. **JUnit**: pruebas de serialización, persistencia, relaciones, temporadas y errores de entrada.

## Repositorio remoto

Repositorio de trabajo: https://github.com/4s3rn4m3/contenido_audiovisuales

Después de revisar los cambios localmente, publicar esta versión con `git add`, `git commit` y `git push` desde una terminal autenticada.
