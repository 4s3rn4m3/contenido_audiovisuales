package model.typecontent;

import java.util.List;
import model.AudiovisualContent;
import model.resource.ViewerSession;
import model.utils.Language;

public class LiveStream extends AudiovisualContent {
  private boolean publishSponsor;
  private List<ViewerSession> viewers;

  public LiveStream(
      String title,
      String description,
      String dateRelease,
      int duration,
      Language language,
      List<ViewerSession> viewers,
      boolean publishSponsor,
      String tag) {
    super(title, description, dateRelease, duration, language, tag);
    this.viewers = viewers;
    this.publishSponsor = publishSponsor;
  }

  public LiveStream(int id, String title, String description, String dateRelease, int duration,
      Language language, List<ViewerSession> viewers, boolean publishSponsor, String tag) {
    super(id, title, description, dateRelease, duration, language, tag);
    this.viewers = viewers;
    this.publishSponsor = publishSponsor;
  }

  public boolean getIsPublishSponsor() {
    return this.publishSponsor;
  }

  public List<ViewerSession> getViewerList() {
    return this.viewers;
  }

  public void setPublishSponsor(boolean publishSponsor) {
    this.publishSponsor = publishSponsor;
  }

  public void addViewer(ViewerSession viewer) {
    this.viewers.add(viewer);
  }

  public int getViewers() {
    return this.viewers.size();
  }

}
