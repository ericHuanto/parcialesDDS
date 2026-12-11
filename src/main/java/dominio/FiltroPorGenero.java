package dominio;

import java.util.Objects;

public class FiltroPorGenero implements Filtro {
  private final TipoGenero tipo;

  public FiltroPorGenero(TipoGenero tipo) {
    this.tipo = Objects.requireNonNull(tipo, "El tipo de género es obligatorio");
  }

  @Override
  public Boolean cumple(Perfil perfil) {
    Genero genero = perfil.getGenero();
    if (genero == null)
      return false;

    return genero.getTipo() == tipo;
  }
}
