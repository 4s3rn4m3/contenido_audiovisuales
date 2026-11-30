package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;
import repository.CsvUtils;

class CsvUtilsTest {
  @Test
  void shouldRoundTripCommasQuotesAndLineBreaks() {
    List<String> original = Arrays.asList("Una película, especial", "Dijo \"hola\"", "línea 1\nlínea 2", "");
    assertEquals(original, CsvUtils.parseLine(CsvUtils.toCsvRow(original)));
  }

  @Test
  void shouldPreserveEmptyFields() {
    assertEquals(Arrays.asList("", "medio", ""), CsvUtils.parseLine(",medio,"));
  }
}
