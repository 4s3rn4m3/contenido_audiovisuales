package model.typecontent;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.AudiovisualContent;
import model.resource.Researcher;
import model.utils.Language;

public class Documentary extends AudiovisualContent {
  private String topic;
  private final List<Researcher> researchers;

  public Documentary(String title, String description, String dateRelease, int duration,
      Language language, List<Researcher> researchers, String tag) {
    super(title, description, dateRelease, duration, language, tag);
    this.researchers = new ArrayList<>(researchers == null ? Collections.emptyList() : researchers);
    this.topic = tag;
  }

  public Documentary(int id, String title, String description, String dateRelease, int duration,
      Language language, List<Researcher> researchers, String tag) {
    super(id, title, description, dateRelease, duration, language, tag);
    this.researchers = new ArrayList<>(researchers == null ? Collections.emptyList() : researchers);
    this.topic = tag;
  }

  public List<Researcher> getResearchers() { return Collections.unmodifiableList(researchers); }
  public String getTopic() { return topic; }
  public void setTopic(String topic) { this.topic = topic; }
  public void addResearch(Researcher researcher) { if (researcher != null) researchers.add(researcher); }
  public boolean removeResearcher(Researcher researcher) { return researchers.remove(researcher); }
}
