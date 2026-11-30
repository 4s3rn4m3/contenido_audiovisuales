package repository;

import java.io.IOException;
import java.util.List;
import model.resource.Actor;
import model.resource.Researcher;

/** Persistence contract for reusable people associated with audiovisual content. */
public interface ResourceRepository {
  void saveActors(List<Actor> actors) throws IOException;
  List<Actor> loadActors() throws IOException;
  void saveResearchers(List<Researcher> researchers) throws IOException;
  List<Researcher> loadResearchers() throws IOException;
}
