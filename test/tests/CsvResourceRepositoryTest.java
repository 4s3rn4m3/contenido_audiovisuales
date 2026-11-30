package tests;

import static org.junit.jupiter.api.Assertions.*;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import model.resource.Actor;
import model.resource.Researcher;
import repository.CsvResourceRepository;

class CsvResourceRepositoryTest {
  @TempDir Path temporaryDirectory;

  @Test
  void shouldSaveAndLoadActorAndResearcherCatalogues() throws IOException {
    CsvResourceRepository repository = new CsvResourceRepository(temporaryDirectory);
    repository.saveActors(Arrays.asList(new Actor(7, "Actor Uno", 40, false, 12)));
    repository.saveResearchers(Arrays.asList(new Researcher(9, "Investigadora Uno")));
    assertEquals("Actor Uno", repository.loadActors().get(0).getName());
    assertEquals(9, repository.loadResearchers().get(0).getId());
  }
}
