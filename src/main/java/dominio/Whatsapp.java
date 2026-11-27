package dominio;

import lombok.NoArgsConstructor;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;

@NoArgsConstructor
@Entity
@DiscriminatorValue("whatsapp")
public class Whatsapp extends MedioContacto {

  public Whatsapp(String telefono) {
    super(telefono);
  }

  @Override
  public void contactar(String mensaje) {
    System.out.println("Enviando mensaje: " + mensaje + " a: " + getDetalle());
  }
}
