package dominio;

import lombok.Getter;
import lombok.NoArgsConstructor;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

@Getter
@NoArgsConstructor
@Entity
@Table(name = "aptos_movilidad_reducida")
public class AptoMovilidadReducida extends Vehiculo {
  @Column(name = "cantidad_sillas_que_entran")
  private Integer cantSillasRuedasEntran;
  @Column(name = "peso_maximo")
  private Double pesoMaximo;
  @Column(name = "medida_rampa")
  private Double medidaRampa;
  @Column(name = "cantidad_anclajes")
  private Integer cantAnclajesSillaRuedas;

  public AptoMovilidadReducida(String modelo, String marca, Integer anio, Integer cantSillasRuedasEntran,
                               Double pesoMaximo, Double medidaRampa, Integer cantAnclajesSillaRuedas) {
    super(modelo, marca, anio);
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
