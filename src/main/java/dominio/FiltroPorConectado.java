package dominio;

public class FiltroPorConectado implements Filtro {
  private final boolean debeEstarConectado;

  public FiltroPorConectado(boolean debeEstarConectado) {
    this.debeEstarConectado = debeEstarConectado;
  }

  @Override
  public Boolean cumple(Perfil perfil) {
    return perfil.getUsuario().estaConectado() == debeEstarConectado;
  }
}
