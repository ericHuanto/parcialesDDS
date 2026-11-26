package dominio;

import lombok.Getter;

@Getter
public class Direccion {
  private String calle;
  private Integer altura;
  private String barrio;
  private Ubicacion ubicacion;

  public Direccion(String calle, Integer altura, String barrio, Ubicacion ubicacion) {
    this.calle = calle;
    this.altura = altura;
    this.barrio = barrio;
    this.ubicacion = ubicacion;
  }
}
