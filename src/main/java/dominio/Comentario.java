package dominio;

import lombok.Getter;
import lombok.NoArgsConstructor;
import javax.persistence.*;
import java.time.LocalDate;

@Getter
@NoArgsConstructor
@Entity
@Table(name = "comentarios")
public class Comentario {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @Column(name = "texto")
  private String texto;
  @Column(name = "fecha")
  private LocalDate fecha;
  @ManyToOne
  @JoinColumn(name = "id_usuario")
  private Usuario comentarista;

  /*
   * Constructor
   */
}
