package dominio;

import lombok.Getter;
import lombok.NoArgsConstructor;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

@Getter
@NoArgsConstructor
@Entity
@Table(name = "ambulancias")
public class Ambulancia extends Vehiculo {
  @Column(name = "tiene_camilla")
  private Boolean tieneCamilla;
  @Column(name = "cantidad_tanques_oxigeno")
  private Integer cantTanquesOxigeno;
  @Column(name = "tiene_desfibrilador")
  private Boolean tieneDesfibrilador;
  @Column(name = "cantidad_botellas_suero")
  private Integer cantBotellasSuero;

  public Ambulancia(String modelo, String marca, Integer anio, Boolean tieneCamilla,
                    Integer cantTanquesOxigeno, Boolean tieneDesfibrilador, Integer cantBotellasSuero) {
    super(modelo, marca, anio);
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
