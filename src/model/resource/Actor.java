package model.resource;

import model.utils.*;

public class Actor {
  private String name;
  private int age;
  private int priceHour;
  private boolean oscarWinner;
  private int moviesWorked;
  private int id;

  public Actor(String name, int age, boolean oscarWinner, int moviesWorked) {
    this.id = GenerateId.generatePositiveNonGuessableInt();
    this.name = name;
    this.age = age;
    this.oscarWinner = oscarWinner;
    this.moviesWorked = moviesWorked;
  }

  public Actor(int id, String name, int age, boolean oscarWinner, int moviesWorked) {

    this.id = id;
    this.name = name;
    this.age = age;
    this.oscarWinner = oscarWinner;
    this.moviesWorked = moviesWorked;
  }

  public int getPriceHour() {
    return this.oscarWinner ? 150 : 35;
  }

  public String getName() {
    return this.name;
  }

  public int getId() {
    return id;
  }

  public int getAge() {
    return age;
  }

  public boolean isOscarWinner() {
    return oscarWinner;
  }

  public int getMoviesWorked() {
    return moviesWorked;
  }

  public String getCv() {
    return "  - Name: "
        + name
        + "\n  - Age: "
        + age
        + "\n  - Oscar Winner: "
        + oscarWinner
        + "\n  - Experience: "
        + moviesWorked
        + " movies done"
        + "\n  - Price for hour: "
        + getPriceHour()
        + "$\n";
  }
}
