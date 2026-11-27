package dominio;

import lombok.Getter;
import lombok.NoArgsConstructor;
import javax.persistence.*;

@Getter
@NoArgsConstructor
@Entity
@Table(name = "direcciones")
public class Direccion {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @Column(name = "calle")
  private String calle;
  @Column(name = "altura")
  private Integer altura;
  @Column(name = "barrio")
  private String barrio;
  @Embedded
  private Ubicacion ubicacion;

  public Direccion(String calle, Integer altura, String barrio, Ubicacion ubicacion) {
    this.calle = calle;
    this.altura = altura;
    this.barrio = barrio;
    this.ubicacion = ubicacion;
  }
}
