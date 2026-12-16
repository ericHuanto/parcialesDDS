package dominio;

import lombok.NoArgsConstructor;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;

@NoArgsConstructor
@Entity
@DiscriminatorValue("convocatoria_publica")
public class ConvocatoriaPublica extends Convocatoria {

  public ConvocatoriaPublica(String nombre, String descripcion, ModalidadConvocatoria modalidad, Usuario usuario) {
    super(nombre, descripcion, modalidad, usuario);
  }

}
