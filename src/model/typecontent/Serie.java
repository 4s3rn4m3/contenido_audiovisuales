package model.typecontent;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.AudiovisualContent;
import model.resource.Actor;
import model.resource.Season;
import model.resource.Session;
import model.utils.Language;

public class Serie extends AudiovisualContent {
  private final List<Actor> actors;
  private final List<Season> seasons;

  /** Backwards-compatible constructor used by the original project. */
  public Serie(String title, String description, String dateRelease, int duration,
      Language language, int seasonCount, int episodesPerSeason, List<Actor> actors, String tag) {
    this(title, description, dateRelease, duration, language,
        createSeasons(seasonCount, episodesPerSeason), actors, tag);
  }

  public Serie(String title, String description, String dateRelease, int duration,
      Language language, List<Season> seasons, List<Actor> actors, String tag) {
    super(title, description, dateRelease, duration, language, tag);
    this.seasons = new ArrayList<>(seasons == null ? Collections.emptyList() : seasons);
    this.actors = new ArrayList<>(actors == null ? Collections.emptyList() : actors);
  }

  /** Constructor used when restoring an existing object from persistent storage. */
  public Serie(int id, String title, String description, String dateRelease, int duration,
      Language language, List<Season> seasons, List<Actor> actors, String tag) {
    super(id, title, description, dateRelease, duration, language, tag);
    this.seasons = new ArrayList<>(seasons == null ? Collections.emptyList() : seasons);
    this.actors = new ArrayList<>(actors == null ? Collections.emptyList() : actors);
  }

  private static List<Season> createSeasons(int count, int episodesPerSeason) {
    if (count < 0 || episodesPerSeason < 0) {
      throw new IllegalArgumentException("Temporadas y episodios no pueden ser negativos.");
    }
    List<Season> result = new ArrayList<>();
    for (int number = 1; number <= count; number++) {
      result.add(new Season(number, episodesPerSeason));
    }
    return result;
  }

  public void addActor(Actor actor) {
    if (actor != null) actors.add(actor);
  }

  public boolean removeActor(Actor actor) { return actors.remove(actor); }
  public List<Actor> getActors() { return Collections.unmodifiableList(actors); }
  public List<Season> getSeasons() { return Collections.unmodifiableList(seasons); }
  public int getNumSeasons() { return seasons.size(); }
  public int getNumEpisodes() {
    return seasons.stream().mapToInt(Season::getEpisodeCount).sum();
  }
  public String getSession() {
    return new Session(getNumSeasons(), getNumEpisodes()).getStats();
  }

}
