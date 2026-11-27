package dominio;

import lombok.Getter;
import lombok.NoArgsConstructor;
import javax.persistence.*;

@Getter
@NoArgsConstructor
@Entity
@Table(name = "acompañantes_terapeuticos")
@PrimaryKeyJoinColumn(name = "id_acompañante_terapeutico") //<-- opcional
public class AcompanianteTerapeutico extends ProfesionalSalud {
  @Column(name = "enfoque")
  private String enfoqueTerapeutico;
  @Column(name = "tipo_acompañante")
  @Enumerated(EnumType.STRING)
  private TipoAcompañamiento tipoAcompañamiento;
  @ManyToOne
  @JoinColumn(name = "id_vehiculo_movilidad_reducida")
  private AptoMovilidadReducida vehiculoAsociado;

  public AcompanianteTerapeutico(String nombre, String apellido, Integer dni, String enfoqueTerapeutico,
                                 TipoAcompañamiento tipoAcompañamiento, AptoMovilidadReducida vehiculoAsociado) {
    super(nombre, apellido, dni);
    this.enfoqueTerapeutico = enfoqueTerapeutico;
    this.tipoAcompañamiento = tipoAcompañamiento;
    this.vehiculoAsociado = vehiculoAsociado;
  }
}
