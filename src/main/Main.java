package main;

import controller.AudiovisualController;
import java.nio.file.Path;
import java.nio.file.Paths;
import repository.CsvAudiovisualRepository;
import repository.CsvResourceRepository;
import view.AudiovisualView;

/** Application entry point. */
public final class Main {
  private Main() {}

  public static void main(String[] args) {
    Path dataDirectory = Paths.get("data");
    AudiovisualController controller =
        new AudiovisualController(
            new CsvAudiovisualRepository(dataDirectory),
            new CsvResourceRepository(dataDirectory),
            new AudiovisualView());
    controller.run();
  }
}
