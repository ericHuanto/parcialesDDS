package dominio;

import lombok.Getter;
import lombok.NoArgsConstructor;
import javax.persistence.*;
import java.util.List;

@Getter
@NoArgsConstructor
@Entity
@Table(name = "postulaciones")
public class Postulacion {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @Column(name = "titulo")
  private String titulo;
  @Column(name = "descripcion")
  private String descripcion;
  @Enumerated(EnumType.STRING)
  @Column(name = "estado_postulacion")
  private EstadoPostulacion estado;
  @OneToMany
  @JoinColumn(name = "id_postulacion")
  private List<EventoPostulacion> eventosPostulacion;
  @OneToMany
  @JoinColumn(name = "id_postulacion")
  private List<Comentario> comentarios;
  @ManyToOne
  @JoinColumn(name = "id_usuario")
  private Usuario postulante;
  @ManyToOne
  @JoinColumn(name = "id_convocatoria")
  private Convocatoria convocatoria;

  /*
   * Constructor
   */

  /*
   * metodos
   */
}
