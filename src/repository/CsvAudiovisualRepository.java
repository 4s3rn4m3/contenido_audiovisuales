package repository;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import model.AudiovisualContent;
import model.resource.Actor;
import model.resource.Place;
import model.resource.Researcher;
import model.resource.Season;
import model.resource.User;
import model.resource.ViewerSession;
import model.typecontent.Documentary;
import model.typecontent.Interview;
import model.typecontent.LiveStream;
import model.typecontent.Movie;
import model.typecontent.Serie;
import model.utils.CITY;
import model.utils.Language;

/** CSV implementation of the audiovisual persistence contract. */
public class CsvAudiovisualRepository implements AudiovisualRepository {
  private final CsvFile csvFile;
  private final Path directory;

  public CsvAudiovisualRepository(Path directory) {
    this(directory, new CsvFile());
  }

  public CsvAudiovisualRepository(Path directory, CsvFile csvFile) {
    this.directory = directory;
    this.csvFile = csvFile;
  }

  @Override
  public void saveAll(List<AudiovisualContent> contents) throws IOException {
    List<List<String>> contentRows = rows("id", "tipo", "titulo", "descripcion", "fecha", "duracion",
        "idioma", "etiqueta", "estudio", "anfitrion", "invitado", "direccion", "ciudad", "patrocinado");
    List<List<String>> actorRows = rows("contenido_id", "actor_id", "nombre", "edad", "oscar", "peliculas");
    List<List<String>> researcherRows = rows("contenido_id", "investigador_id", "nombre");
    List<List<String>> seasonRows = rows("contenido_id", "numero", "episodios", "titulo");
    List<List<String>> viewerRows = rows("contenido_id", "viewer_id", "dispositivo", "ubicacion", "navegador", "email");

    for (AudiovisualContent content : contents) {
      if (content == null) continue;
      List<String> row = new ArrayList<>();
      row.add(String.valueOf(content.getId()));
      row.add(typeOf(content));
      row.add(content.getTitle());
      row.add(content.getDescription());
      row.add(content.getDateRelease());
      row.add(String.valueOf(content.getDuration()));
      row.add(content.getLanguage() == null ? "" : content.getLanguage().name());
      row.add(content.getTag());
      row.add(""); row.add(""); row.add(""); row.add(""); row.add(""); row.add("false");

      if (content instanceof Movie) {
        Movie movie = (Movie) content;
        row.set(8, movie.getStudio());
        for (Actor actor : movie.getActors()) actorRows.add(actorRow(content.getId(), actor));
      } else if (content instanceof Serie) {
        Serie serie = (Serie) content;
        for (Actor actor : serie.getActors()) actorRows.add(actorRow(content.getId(), actor));
        for (Season season : serie.getSeasons()) {
          seasonRows.add(List.of(String.valueOf(content.getId()), String.valueOf(season.getNumber()),
              String.valueOf(season.getEpisodeCount()), season.getTitle()));
        }
      } else if (content instanceof Documentary) {
        for (Researcher researcher : ((Documentary) content).getResearchers()) {
          researcherRows.add(List.of(String.valueOf(content.getId()), String.valueOf(researcher.getId()), researcher.getName()));
        }
      } else if (content instanceof Interview) {
        Interview interview = (Interview) content;
        row.set(9, interview.getHost()); row.set(10, interview.getGuesst());
        if (interview.getPlace() != null) {
          row.set(11, interview.getPlace().getDirection());
          row.set(12, interview.getPlace().getCity().name());
        }
      } else if (content instanceof LiveStream) {
        LiveStream live = (LiveStream) content;
        row.set(13, String.valueOf(live.getIsPublishSponsor()));
        for (ViewerSession viewer : live.getViewerList()) {
          String email = viewer.getUser() == null ? "" : viewer.getUser().getEmail();
          viewerRows.add(List.of(String.valueOf(content.getId()), String.valueOf(viewer.getViewerId()),
              viewer.getDevice(), viewer.getLocation(), viewer.getBrowser(), email));
        }
      }
      contentRows.add(row);
    }

    csvFile.write(directory.resolve("contenidos.csv"), contentRows);
    csvFile.write(directory.resolve("contenido_actores.csv"), actorRows);
    csvFile.write(directory.resolve("contenido_investigadores.csv"), researcherRows);
    csvFile.write(directory.resolve("temporadas.csv"), seasonRows);
    csvFile.write(directory.resolve("sesiones_visualizacion.csv"), viewerRows);
  }

  @Override
  public List<AudiovisualContent> loadAll() throws IOException {
    Map<Integer, List<Actor>> actorsByContent = new HashMap<>();
    Map<Integer, List<Researcher>> researchersByContent = new HashMap<>();
    Map<Integer, List<Season>> seasonsByContent = new HashMap<>();
    Map<Integer, List<ViewerSession>> viewersByContent = new HashMap<>();

    for (List<String> row : dataRows("contenido_actores.csv")) {
      requireColumns(row, 6, "contenido_actores.csv");
      int contentId = number(row.get(0), "contenido_id");
      Actor actor = new Actor(number(row.get(1), "actor_id"), row.get(2), number(row.get(3), "edad"),
          Boolean.parseBoolean(row.get(4)), number(row.get(5), "peliculas"));
      actorsByContent.computeIfAbsent(contentId, ignored -> new ArrayList<>()).add(actor);
    }
    for (List<String> row : dataRows("contenido_investigadores.csv")) {
      requireColumns(row, 3, "contenido_investigadores.csv");
      int contentId = number(row.get(0), "contenido_id");
      researchersByContent.computeIfAbsent(contentId, ignored -> new ArrayList<>())
          .add(new Researcher(number(row.get(1), "investigador_id"), row.get(2)));
    }
    for (List<String> row : dataRows("temporadas.csv")) {
      requireColumns(row, 4, "temporadas.csv");
      int contentId = number(row.get(0), "contenido_id");
      seasonsByContent.computeIfAbsent(contentId, ignored -> new ArrayList<>())
          .add(new Season(number(row.get(1), "numero"), number(row.get(2), "episodios"), row.get(3)));
    }
    for (List<String> row : dataRows("sesiones_visualizacion.csv")) {
      requireColumns(row, 6, "sesiones_visualizacion.csv");
      int contentId = number(row.get(0), "contenido_id");
      User user = row.get(5).isBlank() ? null : new User(row.get(5));
      ViewerSession viewer = new ViewerSession(number(row.get(1), "viewer_id"), row.get(2), row.get(3), user, row.get(4));
      viewersByContent.computeIfAbsent(contentId, ignored -> new ArrayList<>()).add(viewer);
    }

    List<AudiovisualContent> contents = new ArrayList<>();
    for (List<String> row : dataRows("contenidos.csv")) {
      requireColumns(row, 14, "contenidos.csv");
      int id = number(row.get(0), "id");
      String title = row.get(2), description = row.get(3), date = row.get(4), tag = row.get(7);
      int duration = number(row.get(5), "duracion");
      Language language = enumValue(Language.class, row.get(6), Language.SPANISH);
      List<Actor> actors = actorsByContent.getOrDefault(id, new ArrayList<>());
      switch (row.get(1)) {
        case "MOVIE":
          contents.add(new Movie(id, title, description, date, duration, row.get(8), language, actors, tag));
          break;
        case "SERIE":
          contents.add(new Serie(id, title, description, date, duration, language,
              seasonsByContent.getOrDefault(id, new ArrayList<>()), actors, tag));
          break;
        case "DOCUMENTARY":
          contents.add(new Documentary(id, title, description, date, duration, language,
              researchersByContent.getOrDefault(id, new ArrayList<>()), tag));
          break;
        case "INTERVIEW":
          CITY city = enumValue(CITY.class, row.get(12), CITY.CUENCA);
          contents.add(new Interview(id, title, description, date, duration, language,
              new Place(row.get(11), city), tag, row.get(9), row.get(10)));
          break;
        case "LIVE_STREAM":
          contents.add(new LiveStream(id, title, description, date, duration, language,
              viewersByContent.getOrDefault(id, new ArrayList<>()), Boolean.parseBoolean(row.get(13)), tag));
          break;
        default:
          throw new IOException("Tipo de contenido desconocido: " + row.get(1));
      }
    }
    return contents;
  }

  @Override
  public List<AudiovisualContent> findAll() throws IOException { return loadAll(); }

  private List<List<String>> dataRows(String filename) throws IOException {
    List<List<String>> rows = csvFile.read(directory.resolve(filename));
    if (rows.isEmpty()) return rows;
    return new ArrayList<>(rows.subList(1, rows.size()));
  }

  private static List<List<String>> rows(String... header) {
    List<List<String>> result = new ArrayList<>();
    result.add(List.of(header));
    return result;
  }

  private static List<String> actorRow(int contentId, Actor actor) {
    return List.of(String.valueOf(contentId), String.valueOf(actor.getId()), actor.getName(),
        String.valueOf(actor.getAge()), String.valueOf(actor.isOscarWinner()), String.valueOf(actor.getMoviesWorked()));
  }

  private static String typeOf(AudiovisualContent content) throws IOException {
    if (content instanceof Movie) return "MOVIE";
    if (content instanceof Serie) return "SERIE";
    if (content instanceof Documentary) return "DOCUMENTARY";
    if (content instanceof Interview) return "INTERVIEW";
    if (content instanceof LiveStream) return "LIVE_STREAM";
    throw new IOException("Clase de contenido no soportada: " + content.getClass().getName());
  }

  private static void requireColumns(List<String> row, int expected, String filename) throws IOException {
    if (row.size() != expected) throw new IOException("Fila inválida en " + filename + ": se esperaban " + expected + " columnas.");
  }

  private static int number(String value, String field) throws IOException {
    try { return Integer.parseInt(value); }
    catch (NumberFormatException exception) { throw new IOException("Valor numérico inválido en campo " + field + ": " + value, exception); }
  }

  private static <E extends Enum<E>> E enumValue(Class<E> type, String value, E fallback) throws IOException {
    if (value == null || value.isBlank()) return fallback;
    try { return Enum.valueOf(type, value); }
    catch (IllegalArgumentException exception) { throw new IOException("Valor no válido para " + type.getSimpleName() + ": " + value, exception); }
  }
}
