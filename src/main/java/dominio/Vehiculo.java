package dominio;

import lombok.Getter;
import lombok.NoArgsConstructor;
import javax.persistence.*;

@Getter
@NoArgsConstructor
@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public abstract class Vehiculo {
  @Id @GeneratedValue(strategy = GenerationType.SEQUENCE)
  private Long id;
  @Column(name = "modelo")
  private String modelo;
  @Column(name = "marca")
  private String marca;
  @Column(name = "año")
  private Integer año;

  public Vehiculo(String modelo, String marca, Integer anio) {
    this.modelo = modelo;
    this.marca = marca;
    this.año = anio;
  }

  protected abstract Double costoAdicionalPorVehiculo();
}
