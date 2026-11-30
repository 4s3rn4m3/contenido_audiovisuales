package repository;

import java.util.ArrayList;
import java.util.List;

/** Small CSV codec supporting quoted fields, commas, quotes and line breaks. */
public final class CsvUtils {
  private CsvUtils() {}

  public static String escape(String value) {
    if (value == null) return "";
    String normalized = value.replace("\\", "\\\\").replace("\r", "\\r").replace("\n", "\\n");
    if (normalized.contains(",") || normalized.contains("\"")) {
      return "\"" + normalized.replace("\"", "\"\"") + "\"";
    }
    return normalized;
  }

  public static String toCsvRow(List<String> values) {
    StringBuilder row = new StringBuilder();
    for (int index = 0; index < values.size(); index++) {
      if (index > 0) row.append(',');
      row.append(escape(values.get(index)));
    }
    return row.toString();
  }

  public static List<String> parseLine(String line) {
    List<String> values = new ArrayList<>();
    StringBuilder field = new StringBuilder();
    boolean insideQuotes = false;
    for (int index = 0; index < line.length(); index++) {
      char current = line.charAt(index);
      if (current == '"') {
        if (insideQuotes && index + 1 < line.length() && line.charAt(index + 1) == '"') {
          field.append('"');
          index++;
        } else {
          insideQuotes = !insideQuotes;
        }
      } else if (current == ',' && !insideQuotes) {
        values.add(unescape(field.toString()));
        field.setLength(0);
      } else {
        field.append(current);
      }
    }
    if (insideQuotes) throw new IllegalArgumentException("CSV inválido: comillas sin cerrar.");
    values.add(unescape(field.toString()));
    return values;
  }

  private static String unescape(String value) {
    StringBuilder decoded = new StringBuilder();
    for (int index = 0; index < value.length(); index++) {
      char current = value.charAt(index);
      if (current == '\\' && index + 1 < value.length()) {
        char next = value.charAt(index + 1);
        if (next == 'n') { decoded.append('\n'); index++; }
        else if (next == 'r') { decoded.append('\r'); index++; }
        else if (next == '\\') { decoded.append('\\'); index++; }
        else decoded.append(current);
      } else decoded.append(current);
    }
    return decoded.toString();
  }
}
