package dominio;

import lombok.NoArgsConstructor;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;

@NoArgsConstructor
@Entity
@DiscriminatorValue("telegram")
public class Telegram extends MedioContacto {

  public Telegram(String telefono) {
    super(telefono);
  }

  @Override
  public void contactar(String mensaje) {
    System.out.println("Enviando mensaje: " + mensaje + " al telegram: " + getDetalle());
  }
}
