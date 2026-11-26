package dominio;

public class Telegram implements MedioContacto{
  private String telefono;

  public Telegram(String telefono) {
    this.telefono = telefono;
  }

  @Override
  public void contactar(String mensaje) {
    System.out.println("Enviando mensaje: " + mensaje + " al telegram: " + this.telefono);
  }
}
