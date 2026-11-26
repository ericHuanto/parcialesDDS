package dominio;

import lombok.Getter;

@Getter
public class EstadoTraslado {
  private String descripcion;

  public EstadoTraslado(String descripcion) {
    this.descripcion = descripcion;
  }
}
