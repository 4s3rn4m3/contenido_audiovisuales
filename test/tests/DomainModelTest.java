package tests;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.Collections;
import model.resource.Actor;
import model.resource.Researcher;
import model.resource.Season;
import model.typecontent.Documentary;
import model.typecontent.Movie;
import model.typecontent.Serie;
import model.utils.Language;
import org.junit.jupiter.api.Test;

class DomainModelTest {
  @Test
  void seasonShouldValidateNumberAndEpisodeCount() {
    Season season = new Season(2, 10, "Segunda temporada");
    assertEquals(2, season.getNumber());
    assertEquals(10, season.getEpisodeCount());
    assertThrows(IllegalArgumentException.class, () -> new Season(0, 10));
    assertThrows(IllegalArgumentException.class, () -> new Season(1, -1));
  }

  @Test
  void movieShouldManageItsActorList() {
    Actor actor = new Actor(1, "Actor", 30, false, 4);
    Movie movie = new Movie("Título", "Descripción", "2024", 90,
        "Estudio", Language.SPANISH, new ArrayList<>(), "Drama");
    movie.addActor(actor);
    assertEquals(1, movie.getActors().size());
    assertTrue(movie.removeActor(actor));
    assertFalse(movie.removeActor(actor));
    assertEquals(35, actor.getPriceHour());
  }

  @Test
  void seriesAndDocumentaryShouldExposeTheirRelationships() {
    Actor actor = new Actor(2, "Actriz", 25, true, 3);
    Serie serie = new Serie("Serie", "Descripción", "2024", 45, Language.ENGLISH,
        Collections.singletonList(new Season(1, 8)), Collections.singletonList(actor), "Drama");
    assertEquals(1, serie.getNumSeasons());
    assertEquals(8, serie.getNumEpisodes());
    assertEquals("Actriz", serie.getActors().get(0).getName());

    Researcher researcher = new Researcher(3, "Investigador");
    Documentary documentary = new Documentary("Doc", "Descripción", "2024", 60,
        Language.SPANISH, Collections.singletonList(researcher), "Ciencia");
    assertEquals("Investigador", documentary.getResearchers().get(0).getName());
    assertTrue(documentary.removeResearcher(researcher));
    assertTrue(documentary.getResearchers().isEmpty());
  }
}
