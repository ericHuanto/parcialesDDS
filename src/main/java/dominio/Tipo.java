package dominio;

import lombok.Getter;
import java.util.List;
import java.util.Objects;

@Getter
public class Tipo implements Filtro {
  private final String nombre;
  private final List<Filtro> filtros;

  public Tipo(String nombre, List<Filtro> filtros) {
    checkDatos(nombre, filtros);
    this.nombre = nombre;
    this.filtros = List.copyOf(filtros);
  }

  @Override
  public Boolean cumple(Perfil perfil) {
    return filtros.stream().allMatch(f -> f.cumple(perfil));
  }

  //=============== FUNCIONES AUXILIARES ====================
  private void checkDatos(String nombre, List<Filtro> filtros) {
    Objects.requireNonNull(nombre, "El nombre del Tipo es obligatorio");
    Objects.requireNonNull(filtros, "La lista de filtros es obligatoria");
    if (filtros.isEmpty())
      throw new IllegalArgumentException("La lista de filtros no puede estar vacía");
  }
}
