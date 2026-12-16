package dominio;

import lombok.Getter;
import javax.persistence.*;

@Getter
@Entity
@Table(name = "modalidades_convocatoria")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_modalidad")
public abstract class ModalidadConvocatoria {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  /*
   * Constructor
   */

  /*
   * metodos
   */
}
