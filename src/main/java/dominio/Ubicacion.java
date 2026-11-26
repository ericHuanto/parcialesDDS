package dominio;

import lombok.Getter;

@Getter
public class Ubicacion {
  private Double coordenadaX;
  private Double coordenadaY;

  public Ubicacion(Double coordenadaX, Double coordenadaY) {
    this.coordenadaX = coordenadaX;
    this.coordenadaY = coordenadaY;
  }
}
