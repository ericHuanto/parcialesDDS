package dominio;

import lombok.Getter;
import java.util.Objects;

@Getter
public class Genero {
  private SubTipoGenero subTipo;
  private String descripcion;

  public Genero(SubTipoGenero subTipo, String descripcion) {
    this.subTipo = Objects.requireNonNull(subTipo, "El subtipo de género es obligatorio");
    this.descripcion = descripcion;
  }

  public TipoGenero getTipo() {
    return subTipo.getTipoGenero();
  }
}
