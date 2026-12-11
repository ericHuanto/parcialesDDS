package dominio;

public class FiltroPorFoto implements Filtro {
  private final boolean debeTenerFoto;

  public FiltroPorFoto(boolean debeTenerFoto) {
    this.debeTenerFoto = debeTenerFoto;
  }

  @Override
  public Boolean cumple(Perfil perfil) {
    return perfil.tieneFotoAdecuada() == debeTenerFoto;
  }
}
