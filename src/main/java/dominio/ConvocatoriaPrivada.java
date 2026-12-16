package dominio;

import lombok.NoArgsConstructor;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;

@NoArgsConstructor
@Entity
@DiscriminatorValue("convocatoria_privada")
public class ConvocatoriaPrivada extends Convocatoria {

  public ConvocatoriaPrivada(String nombre, String descripcion, ModalidadConvocatoria modalidad, Usuario usuario) {
    super(nombre, descripcion, modalidad, usuario);
  }

}
