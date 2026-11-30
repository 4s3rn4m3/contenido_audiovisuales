package model.typecontent;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.AudiovisualContent;
import model.resource.Actor;
import model.utils.Language;

public class Movie extends AudiovisualContent {
  private String studio;
  private final List<Actor> actors;

  public Movie(String title, String description, String dateRelease, int duration,
      String studio, Language language, List<Actor> actors, String tag) {
    super(title, description, dateRelease, duration, language, tag);
    this.studio = studio;
    this.actors = new ArrayList<>(actors == null ? Collections.emptyList() : actors);
  }

  public Movie(int id, String title, String description, String dateRelease, int duration,
      String studio, Language language, List<Actor> actors, String tag) {
    super(id, title, description, dateRelease, duration, language, tag);
    this.studio = studio;
    this.actors = new ArrayList<>(actors == null ? Collections.emptyList() : actors);
  }

  public String getStudio() { return studio; }
  public String getStrudio() { return studio; } // Compatibility with the original API.
  public void setStudio(String studio) { this.studio = studio; }
  public void addActor(Actor actor) { if (actor != null) actors.add(actor); }
  public boolean removeActor(Actor actor) { return actors.remove(actor); }
  public List<Actor> getActors() { return Collections.unmodifiableList(actors); }
}
