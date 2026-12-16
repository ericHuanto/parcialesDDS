package dominio;

import lombok.Getter;
import javax.persistence.*;

@Getter
@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public abstract class EventoAuditoria {
  @Id @GeneratedValue(strategy = GenerationType.SEQUENCE)
  private Long id;

  /*
   * Constructor
   */
}
