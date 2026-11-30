package model.resource;

/** Represents one season of a television series. */
public final class Season {
  private final int number;
  private final int episodeCount;
  private final String title;

  public Season(int number, int episodeCount) {
    this(number, episodeCount, "Temporada " + number);
  }

  public Season(int number, int episodeCount, String title) {
    if (number < 1) {
      throw new IllegalArgumentException("El número de temporada debe ser positivo.");
    }
    if (episodeCount < 0) {
      throw new IllegalArgumentException("El número de episodios no puede ser negativo.");
    }
    if (title == null || title.isBlank()) {
      throw new IllegalArgumentException("El título de la temporada es obligatorio.");
    }
    this.number = number;
    this.episodeCount = episodeCount;
    this.title = title;
  }

  public int getNumber() { return number; }
  public int getEpisodeCount() { return episodeCount; }
  public String getTitle() { return title; }
}
