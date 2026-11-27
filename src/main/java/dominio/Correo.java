package dominio;

import lombok.Getter;
import lombok.NoArgsConstructor;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;

@Getter
@NoArgsConstructor
@Entity
@DiscriminatorValue("email")
public class Correo extends MedioContacto {

  public Correo(String email) {
    super(email);
  }

  @Override
  public void contactar(String mensaje) {
    System.out.println("Enviando mensaje: " + mensaje + " al correo: " + this.getDetalle());
  }
}
