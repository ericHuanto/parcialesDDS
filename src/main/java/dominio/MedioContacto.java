package dominio;

import lombok.NoArgsConstructor;
import javax.persistence.*;

@NoArgsConstructor
@Entity
@Table(name = "contactos")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_contacto")
public abstract class MedioContacto {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @Column(name = "detalle")
  private String datoContacto;

  protected MedioContacto(String datoContacto) {
    this.datoContacto = datoContacto;
  }

  public String getDetalle() {
    return this.datoContacto;
  }

  protected abstract void contactar(String mensaje);
}
