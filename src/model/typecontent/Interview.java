package model.typecontent;

import model.AudiovisualContent;
import model.resource.Place;
import model.utils.Language;

public class Interview extends AudiovisualContent {
  private String host;
  private String guesst;
  private Place place;

  public Interview(
      String title,
      String description,
      String dateRelease,
      int duration,
      Language language,
      Place place,
      String tag,
      String host,
      String guesst) {
    super(title, description, dateRelease, duration, language, tag);
    this.host = host;
    this.guesst = guesst;
    this.place = place;
  }

  public Interview(int id, String title, String description, String dateRelease, int duration,
      Language language, Place place, String tag, String host, String guesst) {
    super(id, title, description, dateRelease, duration, language, tag);
    this.host = host;
    this.guesst = guesst;
    this.place = place;
  }

  public String getHost() {
    return this.host;
  }

  public String getGuesst() {
    return this.guesst;
  }

  public void setHost(String host) {
    this.host = host;
  }

  public void setGuesst(String guesst) {
    this.guesst = guesst;
  }

  public Place getPlace() {
    return this.place;
  }

}
