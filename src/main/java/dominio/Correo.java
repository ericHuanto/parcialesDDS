package dominio;

import lombok.Getter;

@Getter
public class Correo implements MedioContacto{
  private String email;

  public Correo(String email) {
    this.email = email;
  }

  @Override
  public void contactar(String mensaje) {
    System.out.println("Enviando mensaje: " + mensaje + " al correo: " + this.email);
  }
}
