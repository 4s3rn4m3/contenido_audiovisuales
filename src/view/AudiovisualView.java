package view;

import java.util.List;
import java.util.Scanner;
import model.AudiovisualContent;
import model.resource.Actor;
import model.resource.Researcher;
import model.resource.Season;
import model.typecontent.Documentary;
import model.typecontent.Interview;
import model.typecontent.LiveStream;
import model.typecontent.Movie;
import model.typecontent.Serie;

/** Console-only presentation layer. It does not access repositories or mutate the model. */
public class AudiovisualView {
  private final Scanner scanner;

  public AudiovisualView() { this(new Scanner(System.in)); }
  public AudiovisualView(Scanner scanner) { this.scanner = scanner; }

  public void showMenu() {
    System.out.println("\n====================================");
    System.out.println("   GESTOR DE CONTENIDO AUDIOVISUAL");
    System.out.println("====================================");
    System.out.println("1. Mostrar contenidos audiovisuales");
    System.out.println("2. Crear película");
    System.out.println("3. Crear serie de TV");
    System.out.println("4. Crear documental");
    System.out.println("5. Mostrar actores");
    System.out.println("6. Registrar actor");
    System.out.println("7. Mostrar investigadores");
    System.out.println("8. Registrar investigador");
    System.out.println("9. Guardar información CSV");
    System.out.println("0. Guardar y salir");
  }

  public int readInt(String prompt) {
    while (true) {
      System.out.print(prompt);
      String value = scanner.nextLine().trim();
      try { return Integer.parseInt(value); }
      catch (NumberFormatException exception) { showMessage("Ingrese un número válido."); }
    }
  }

  public String readText(String prompt) {
    System.out.print(prompt);
    return scanner.nextLine().trim();
  }

  public boolean readBoolean(String prompt) {
    while (true) {
      String value = readText(prompt + " (s/n): ");
      if (value.equalsIgnoreCase("s") || value.equalsIgnoreCase("si")) return true;
      if (value.equalsIgnoreCase("n") || value.equalsIgnoreCase("no")) return false;
      showMessage("Responda s o n.");
    }
  }

  public void showContents(List<AudiovisualContent> contents) {
    if (contents.isEmpty()) { showMessage("No hay contenidos registrados."); return; }
    for (AudiovisualContent content : contents) {
      System.out.println("\n------------------------------------");
      System.out.println(content.getClass().getSimpleName() + " | ID: " + content.getId());
      System.out.println("Título: " + content.getTitle());
      System.out.println("Descripción: " + content.getDescription());
      System.out.println("Estreno: " + content.getDateRelease() + " | Duración: " + content.getDuration());
      System.out.println("Idioma: " + content.getLanguage() + " | Etiqueta: " + content.getTag());
      if (content instanceof Movie) {
        Movie movie = (Movie) content;
        System.out.println("Estudio: " + movie.getStudio());
        showActorNames(movie.getActors());
      } else if (content instanceof Serie) {
        Serie serie = (Serie) content;
        System.out.println("Temporadas: " + serie.getNumSeasons());
        for (Season season : serie.getSeasons()) {
          System.out.println("  " + season.getTitle() + ": " + season.getEpisodeCount() + " episodios");
        }
        showActorNames(serie.getActors());
      } else if (content instanceof Documentary) {
        System.out.println("Investigadores:");
        for (Researcher researcher : ((Documentary) content).getResearchers()) {
          System.out.println("  - " + researcher.getName());
        }
      } else if (content instanceof Interview) {
        Interview interview = (Interview) content;
        System.out.println("Anfitrión: " + interview.getHost() + " | Invitado: " + interview.getGuesst());
      } else if (content instanceof LiveStream) {
        LiveStream live = (LiveStream) content;
        System.out.println("Patrocinado: " + live.getIsPublishSponsor() + " | Visualizadores: " + live.getViewers());
      }
    }
  }

  public void showActors(List<Actor> actors) {
    if (actors.isEmpty()) { showMessage("No hay actores registrados."); return; }
    for (Actor actor : actors) System.out.println(actor.getId() + " | " + actor.getName() +
        " | edad: " + actor.getAge() + " | Oscar: " + actor.isOscarWinner());
  }

  public void showResearchers(List<Researcher> researchers) {
    if (researchers.isEmpty()) { showMessage("No hay investigadores registrados."); return; }
    for (Researcher researcher : researchers) System.out.println(researcher.getId() + " | " + researcher.getName());
  }

  public void showMessage(String message) { System.out.println(message); }

  private void showActorNames(List<Actor> actors) {
    System.out.println("Actores:");
    for (Actor actor : actors) System.out.println("  - " + actor.getName());
  }
}
