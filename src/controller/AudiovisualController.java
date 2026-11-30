package controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import model.AudiovisualContent;
import model.resource.Actor;
import model.resource.Researcher;
import model.resource.Season;
import model.typecontent.Documentary;
import model.typecontent.Movie;
import model.typecontent.Serie;
import model.utils.Language;
import repository.AudiovisualRepository;
import repository.ResourceRepository;
import view.AudiovisualView;

/** Coordinates user actions, domain objects and persistence (MVC controller). */
public class AudiovisualController {
  private final AudiovisualRepository audiovisualRepository;
  private final ResourceRepository resourceRepository;
  private final AudiovisualView view;
  private final List<AudiovisualContent> contents = new ArrayList<>();
  private final List<Actor> actors = new ArrayList<>();
  private final List<Researcher> researchers = new ArrayList<>();

  public AudiovisualController(AudiovisualRepository audiovisualRepository,
      ResourceRepository resourceRepository, AudiovisualView view) {
    this.audiovisualRepository = audiovisualRepository;
    this.resourceRepository = resourceRepository;
    this.view = view;
  }

  public void run() {
    loadInitialData();
    boolean running = true;
    while (running) {
      view.showMenu();
      int option = view.readInt("Seleccione una opción: ");
      try {
        switch (option) {
          case 1: view.showContents(contents); break;
          case 2: createMovie(); break;
          case 3: createSeries(); break;
          case 4: createDocumentary(); break;
          case 5: view.showActors(actors); break;
          case 6: createActor(); break;
          case 7: view.showResearchers(researchers); break;
          case 8: createResearcher(); break;
          case 9: saveData(); break;
          case 0: saveData(); running = false; break;
          default: view.showMessage("Opción no válida.");
        }
      } catch (IOException | IllegalArgumentException exception) {
        view.showMessage("No se pudo completar la operación: " + exception.getMessage());
      }
    }
    view.showMessage("Aplicación finalizada.");
  }

  private void loadInitialData() {
    try {
      contents.addAll(audiovisualRepository.loadAll());
      actors.addAll(resourceRepository.loadActors());
      researchers.addAll(resourceRepository.loadResearchers());
      view.showMessage("Datos cargados: " + contents.size() + " contenidos, " + actors.size() +
          " actores y " + researchers.size() + " investigadores.");
    } catch (IOException exception) {
      view.showMessage("No se pudieron cargar los datos: " + exception.getMessage());
    }
  }

  private void createMovie() {
    String title = requiredText("Título: ");
    String description = requiredText("Descripción: ");
    String date = requiredText("Fecha de estreno: ");
    int duration = positiveInt("Duración en minutos: ");
    String studio = requiredText("Estudio: ");
    Language language = readLanguage();
    String tag = requiredText("Género/etiqueta: ");
    contents.add(new Movie(title, description, date, duration, studio, language, new ArrayList<>(actors), tag));
    view.showMessage("Película registrada.");
  }

  private void createSeries() {
    String title = requiredText("Título: ");
    String description = requiredText("Descripción: ");
    String date = requiredText("Fecha de estreno: ");
    int duration = positiveInt("Duración aproximada por episodio (minutos): ");
    int seasonCount = positiveInt("Número de temporadas: ");
    List<Season> seasons = new ArrayList<>();
    for (int number = 1; number <= seasonCount; number++) {
      int episodes = positiveInt("Episodios de la temporada " + number + ": ");
      seasons.add(new Season(number, episodes));
    }
    Language language = readLanguage();
    String tag = requiredText("Género/etiqueta: ");
    contents.add(new Serie(title, description, date, duration, language, seasons, new ArrayList<>(actors), tag));
    view.showMessage("Serie registrada.");
  }

  private void createDocumentary() {
    String title = requiredText("Título: ");
    String description = requiredText("Descripción: ");
    String date = requiredText("Fecha de estreno: ");
    int duration = positiveInt("Duración en minutos: ");
    Language language = readLanguage();
    String tag = requiredText("Tema/etiqueta: ");
    contents.add(new Documentary(title, description, date, duration, language, new ArrayList<>(researchers), tag));
    view.showMessage("Documental registrado.");
  }

  private void createActor() {
    String name = requiredText("Nombre del actor: ");
    int age = positiveInt("Edad: ");
    boolean oscar = view.readBoolean("¿Ganador de un Oscar?");
    int movies = positiveInt("Películas en las que ha participado: ");
    actors.add(new Actor(name, age, oscar, movies));
    view.showMessage("Actor registrado.");
  }

  private void createResearcher() {
    researchers.add(new Researcher(requiredText("Nombre del investigador: ")));
    view.showMessage("Investigador registrado.");
  }

  private void saveData() throws IOException {
    audiovisualRepository.saveAll(contents);
    resourceRepository.saveActors(actors);
    resourceRepository.saveResearchers(researchers);
    view.showMessage("Información guardada correctamente en archivos CSV.");
  }

  private String requiredText(String prompt) {
    while (true) {
      String value = view.readText(prompt);
      if (!value.isBlank()) return value;
      view.showMessage("El valor no puede estar vacío.");
    }
  }

  private int positiveInt(String prompt) {
    while (true) {
      int value = view.readInt(prompt);
      if (value > 0) return value;
      view.showMessage("Ingrese un valor mayor que cero.");
    }
  }

  private Language readLanguage() {
    Language[] values = Language.values();
    view.showMessage("Idiomas disponibles:");
    for (int index = 0; index < values.length; index++) view.showMessage((index + 1) + ". " + values[index]);
    while (true) {
      int choice = view.readInt("Idioma: ");
      if (choice >= 1 && choice <= values.length) return values[choice - 1];
      view.showMessage("Seleccione un idioma de la lista.");
    }
  }
}
