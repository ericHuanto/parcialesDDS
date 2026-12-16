package dominio;

import lombok.Getter;
import lombok.NoArgsConstructor;
import javax.persistence.*;

@Getter
@NoArgsConstructor
@Entity
@Table(name = "convocatorias")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_convocatoria")
public abstract class Convocatoria {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @Column(name = "nombre")
  private String nombre;
  @Column(name = "descripcion")
  private String descripcion;
  @ManyToOne
  @JoinColumn(name = "id_modalidad")
  private ModalidadConvocatoria modalidad;
  @ManyToOne
  @JoinColumn(name = "id_usuario")
  private Usuario convocante;

  protected Convocatoria(String nombre, String descripcion, ModalidadConvocatoria modalidad, Usuario usuario) {
    this.nombre = nombre;
    this.descripcion = descripcion;
    this.modalidad = modalidad;
    this.convocante = usuario;
  }

  /*
   * metodos
   */
}
