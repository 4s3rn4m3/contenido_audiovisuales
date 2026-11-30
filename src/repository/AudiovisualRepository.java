package repository;

import java.io.IOException;
import java.util.List;
import model.AudiovisualContent;

/** Persistence contract for the audiovisual catalogue. */
public interface AudiovisualRepository {
  void saveAll(List<AudiovisualContent> contents) throws IOException;
  List<AudiovisualContent> loadAll() throws IOException;
  List<AudiovisualContent> findAll() throws IOException;
}
