package dominio;

import lombok.Getter;

@Getter
public class Whatsapp implements MedioContacto{
  private String telefono;

  public Whatsapp(String telefono) {
    this.telefono = telefono;
  }

  @Override
  public void contactar(String mensaje) {
    System.out.println("Enviando mensaje: " + mensaje + " a: " + this.telefono);
  }
}
