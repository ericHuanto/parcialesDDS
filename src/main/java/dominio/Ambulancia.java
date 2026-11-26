package dominio;

import lombok.Getter;

@Getter
public class Ambulancia extends Vehiculo{
  private Boolean tieneCamilla;
  private Integer cantTanquesOxigeno;
  private Boolean tieneDesfibrilador;
  private Integer cantBotellasSuero;

  public Ambulancia(String modelo, String marca, int año, boolean tieneCamilla,
                    int cantTanquesOxigeno, boolean tieneDesfibrilador, int cantBotellasSuero) {
    super(modelo, marca, año);
    this.tieneCamilla = tieneCamilla;
    this.cantTanquesOxigeno = cantTanquesOxigeno;
    this.tieneDesfibrilador = tieneDesfibrilador;
    this.cantBotellasSuero = cantBotellasSuero;
  }

  @Override
  protected Double costoAdicionalPorVehiculo() {
    return 0.0;
  }
}
