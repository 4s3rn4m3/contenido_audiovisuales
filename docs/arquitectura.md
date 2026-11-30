# Arquitectura MVC y decisiones de diseño

El programa separa las responsabilidades en tres capas:

- **Modelo (`model/`)**: representa el contenido audiovisual y sus recursos relacionados (actores, investigadores, temporadas, lugares y sesiones de visualización). No depende de la capa de persistencia.
- **Vista (`view/`)**: `AudiovisualView` presenta el menú, solicita datos y muestra resultados en consola. No lee ni escribe archivos.
- **Controlador (`controller/`)**: `AudiovisualController` coordina las acciones del usuario, el modelo y los repositorios.

## Persistencia

`AudiovisualRepository` y `ResourceRepository` definen contratos. `CsvAudiovisualRepository` y `CsvResourceRepository` implementan dichos contratos y delegan el formato CSV en `CsvFile`/`CsvUtils`.

Archivos generados en `data/`:

- `contenidos.csv`: datos principales de películas, series, documentales, entrevistas y transmisiones.
- `actores.csv` / `investigadores.csv`: catálogos de personas.
- `contenido_actores.csv` / `contenido_investigadores.csv`: relaciones entre los contenidos y las personas.
- `temporadas.csv`: temporadas y cantidad de episodios por temporada.
- `sesiones_visualizacion.csv`: visualizadores asociados a transmisiones en vivo.

## Aplicación de SOLID

- **SRP**: vista, controlador, repositorios y utilidades CSV tienen responsabilidades diferenciadas.
- **OCP**: el controlador depende de interfaces de repositorio; pueden añadirse otras implementaciones sin cambiar su flujo principal.
- **LSP**: los tipos concretos de contenido pueden tratarse como `AudiovisualContent` en el catálogo.
- **ISP**: la persistencia del catálogo y la persistencia de recursos se separan en contratos pequeños.
- **DIP**: el controlador recibe abstracciones (`AudiovisualRepository` y `ResourceRepository`) por constructor.

## Pruebas

Las pruebas JUnit 5 verifican el formato CSV, el guardado/recuperación de películas, series y documentales, las relaciones entre contenidos y recursos, temporadas, archivos inexistentes y filas mal formadas.
