package model.resource;

import model.utils.CITY;
import model.utils.GenerateId;

public class Place {

  private String direction;
  private CITY city;
  private int id;

  public Place(String direction, CITY city) {
    this.id = GenerateId.generatePositiveNonGuessableInt();
    this.direction = direction;
    this.city = city;
  }

  public Place(int id, String direction, CITY city) {
    this.id = id;
    this.direction = direction;
    this.city = city;
  }

  public int getId() {
    return id;
  }

  public String getDirection() {
    return direction;
  }

  public CITY getCity() {
    return city;
  }
}
