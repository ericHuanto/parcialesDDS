package dominio;

public class AptoMovilidadReducida extends Vehiculo{
  private Integer cantSillasRuedasEntran;
  private Double pesoMaximo;
  private Double medidaRampa;
  private Integer cantAnclajesSillaRuedas;

  public AptoMovilidadReducida(String modelo, String marca, Integer año, Integer cantSillasRuedasEntran,
                               Double pesoMaximo, Double medidaRampa, Integer cantAnclajesSillaRuedas) {
    super(modelo, marca, año);
    this.cantSillasRuedasEntran = cantSillasRuedasEntran;
    this.pesoMaximo = pesoMaximo;
    this.medidaRampa = medidaRampa;
    this.cantAnclajesSillaRuedas = cantAnclajesSillaRuedas;
  }

  @Override
  protected Double costoAdicionalPorVehiculo() {
    return 0.0;
  }
}
