package repository;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Handles UTF-8 CSV file input/output independently from business objects. */
public class CsvFile {
  public void write(Path path, List<List<String>> rows) throws IOException {
    Path parent = path.getParent();
    if (parent != null) Files.createDirectories(parent);
    try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
      for (List<String> row : rows) {
        writer.write(CsvUtils.toCsvRow(row));
        writer.newLine();
      }
    }
  }

  public List<List<String>> read(Path path) throws IOException {
    List<List<String>> rows = new ArrayList<>();
    if (!Files.exists(path)) return rows;
    try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
      String line;
      while ((line = reader.readLine()) != null) {
        if (!line.isBlank()) {
          try {
            rows.add(CsvUtils.parseLine(line));
          } catch (IllegalArgumentException exception) {
            throw new IOException("Error al leer CSV " + path + ": " + exception.getMessage(), exception);
          }
        }
      }
    }
    return rows;
  }
}
