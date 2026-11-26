package dominio;

public abstract class Vehiculo {
  private String modelo;
  private String marca;
  private Integer año;

  public Vehiculo(String modelo, String marca, Integer año) {
    this.modelo = modelo;
    this.marca = marca;
    this.año = año;
  }

  protected abstract Double costoAdicionalPorVehiculo();
}
