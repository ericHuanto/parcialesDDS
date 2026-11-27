package dominio;

import lombok.Getter;
import lombok.NoArgsConstructor;
import javax.persistence.*;

@Getter
@NoArgsConstructor
@Entity
@Table(name = "estados_traslado")
public class EstadoTraslado {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @Column(name = "descripcion")
  private String descripcion;

  public EstadoTraslado(String descripcion) {
    this.descripcion = descripcion;
  }
}
