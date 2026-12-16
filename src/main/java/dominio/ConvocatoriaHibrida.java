package dominio;

import lombok.NoArgsConstructor;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;

@NoArgsConstructor
@Entity
@DiscriminatorValue("convocatoria_hibrida")
public class ConvocatoriaHibrida extends Convocatoria {

  public ConvocatoriaHibrida(String nombre, String descripcion, ModalidadConvocatoria modalidad, Usuario usuario) {
    super(nombre, descripcion, modalidad, usuario);
  }

}
