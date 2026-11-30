package repository;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import model.resource.Actor;
import model.resource.Researcher;

/** Stores actor and researcher catalogues in their own UTF-8 CSV files. */
public class CsvResourceRepository implements ResourceRepository {
  private final Path directory;
  private final CsvFile csvFile;

  public CsvResourceRepository(Path directory) { this(directory, new CsvFile()); }
  public CsvResourceRepository(Path directory, CsvFile csvFile) {
    this.directory = directory;
    this.csvFile = csvFile;
  }

  @Override
  public void saveActors(List<Actor> actors) throws IOException {
    List<List<String>> rows = new ArrayList<>();
    rows.add(List.of("id", "nombre", "edad", "ganador_oscar", "peliculas"));
    for (Actor actor : actors) rows.add(List.of(String.valueOf(actor.getId()), actor.getName(),
        String.valueOf(actor.getAge()), String.valueOf(actor.isOscarWinner()), String.valueOf(actor.getMoviesWorked())));
    csvFile.write(directory.resolve("actores.csv"), rows);
  }

  @Override
  public List<Actor> loadActors() throws IOException {
    List<Actor> result = new ArrayList<>();
    List<List<String>> rows = csvFile.read(directory.resolve("actores.csv"));
    for (int index = rows.isEmpty() ? 0 : 1; index < rows.size(); index++) {
      List<String> row = rows.get(index);
      if (row.size() != 5) throw new IOException("Fila inválida en actores.csv");
      try { result.add(new Actor(Integer.parseInt(row.get(0)), row.get(1), Integer.parseInt(row.get(2)),
          Boolean.parseBoolean(row.get(3)), Integer.parseInt(row.get(4)))); }
      catch (NumberFormatException exception) { throw new IOException("Datos numéricos inválidos en actores.csv", exception); }
    }
    return result;
  }

  @Override
  public void saveResearchers(List<Researcher> researchers) throws IOException {
    List<List<String>> rows = new ArrayList<>();
    rows.add(List.of("id", "nombre"));
    for (Researcher researcher : researchers) rows.add(List.of(String.valueOf(researcher.getId()), researcher.getName()));
    csvFile.write(directory.resolve("investigadores.csv"), rows);
  }

  @Override
  public List<Researcher> loadResearchers() throws IOException {
    List<Researcher> result = new ArrayList<>();
    List<List<String>> rows = csvFile.read(directory.resolve("investigadores.csv"));
    for (int index = rows.isEmpty() ? 0 : 1; index < rows.size(); index++) {
      List<String> row = rows.get(index);
      if (row.size() != 2) throw new IOException("Fila inválida en investigadores.csv");
      try { result.add(new Researcher(Integer.parseInt(row.get(0)), row.get(1))); }
      catch (NumberFormatException exception) { throw new IOException("ID inválido en investigadores.csv", exception); }
    }
    return result;
  }
}
