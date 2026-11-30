package model.resource;

import model.utils.GenerateId;

public class Researcher {

  private int id;
  private String name;

  public Researcher(String name) {
    this.id = GenerateId.generatePositiveNonGuessableInt();
    this.name = name;
  }

  public Researcher(int id, String name) {
    this.id = id;
    this.name = name;
  }

  public int getId() {
    return id;
  }

  public String getName() {
    return name;
  }
}
