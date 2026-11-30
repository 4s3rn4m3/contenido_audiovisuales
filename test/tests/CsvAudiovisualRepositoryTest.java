package tests;

import static org.junit.jupiter.api.Assertions.*;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import model.AudiovisualContent;
import model.resource.Actor;
import model.resource.Researcher;
import model.resource.Season;
import model.resource.Place;
import model.resource.User;
import model.resource.ViewerSession;
import model.typecontent.Interview;
import model.typecontent.LiveStream;
import model.utils.CITY;
import model.typecontent.Documentary;
import model.typecontent.Movie;
import model.typecontent.Serie;
import model.utils.Language;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import repository.CsvAudiovisualRepository;

class CsvAudiovisualRepositoryTest {
  @TempDir Path temporaryDirectory;

  @Test
  void shouldPersistMoviesSeriesDocumentariesAndTheirRelationships() throws IOException {
    Actor actor = new Actor(11, "Actriz, \"A\"", 31, true, 8);
    Researcher researcher = new Researcher(21, "Dra. Ana\nPérez");
    List<AudiovisualContent> original = Arrays.asList(
        new Movie(101, "Película", "Descripción", "2024-01-01", 100,
            "Estudio", Language.SPANISH, Collections.singletonList(actor), "Drama"),
        new Serie(102, "Serie", "Descripción de serie", "2023-01-01", 45,
            Language.ENGLISH, Arrays.asList(new Season(1, 8), new Season(2, 10, "Segunda")),
            Collections.singletonList(actor), "Ciencia ficción"),
        new Documentary(103, "Documental", "Descripción", "2022-01-01", 70,
            Language.SPANISH, Collections.singletonList(researcher), "Historia"));

    CsvAudiovisualRepository repository = new CsvAudiovisualRepository(temporaryDirectory);
    repository.saveAll(original);
    List<AudiovisualContent> restored = repository.loadAll();

    assertEquals(3, restored.size());
    Movie movie = assertInstanceOf(Movie.class, restored.get(0));
    assertEquals(101, movie.getId());
    assertEquals("Actriz, \"A\"", movie.getActors().get(0).getName());
    Serie serie = assertInstanceOf(Serie.class, restored.get(1));
    assertEquals(2, serie.getSeasons().size());
    assertEquals(18, serie.getNumEpisodes());
    Documentary documentary = assertInstanceOf(Documentary.class, restored.get(2));
    assertEquals("Dra. Ana\nPérez", documentary.getResearchers().get(0).getName());
  }

  @Test
  void shouldRestoreInterviewAndLiveStreamIncludingTheirIdsAndViewers() throws IOException {
    Interview interview = new Interview(201, "Entrevista", "Conversación", "2021-02-03", 30,
        Language.SPANISH, new Place("Centro", CITY.CUENCA), "Cultura", "Ana", "Luis");
    ViewerSession viewer = new ViewerSession(301, "Laptop", "Ecuador", new User("viewer@example.com"), "Firefox");
    LiveStream live = new LiveStream(202, "Directo", "Transmisión", "2025-01-01", 90,
        Language.SPANISH, Collections.singletonList(viewer), true, "Educación");
    CsvAudiovisualRepository repository = new CsvAudiovisualRepository(temporaryDirectory);
    repository.saveAll(Arrays.asList(interview, live));

    List<AudiovisualContent> restored = repository.loadAll();
    Interview restoredInterview = assertInstanceOf(Interview.class, restored.get(0));
    assertEquals(201, restoredInterview.getId());
    assertEquals("Ana", restoredInterview.getHost());
    LiveStream restoredLive = assertInstanceOf(LiveStream.class, restored.get(1));
    assertEquals(202, restoredLive.getId());
    assertEquals("viewer@example.com", restoredLive.getViewerList().get(0).getUser().getEmail());
  }

  @Test
  void missingFilesShouldProduceAnEmptyCatalogue() throws IOException {
    assertTrue(new CsvAudiovisualRepository(temporaryDirectory).loadAll().isEmpty());
  }

  @Test
  void malformedRowsShouldReportAnIOException() throws IOException {
    java.nio.file.Files.createDirectories(temporaryDirectory);
    java.nio.file.Files.writeString(temporaryDirectory.resolve("contenidos.csv"),
        "id,tipo,titulo,descripcion,fecha,duracion,idioma,etiqueta,estudio,anfitrion,invitado,direccion,ciudad,patrocinado\n" +
        "1,MOVIE,titulo,desc,2020,abc,SPANISH,drama,studio,,,,,false\n");
    assertThrows(IOException.class, () -> new CsvAudiovisualRepository(temporaryDirectory).loadAll());
  }
}
