package dominio;

import persistencia.PerfilRepository;
import java.util.List;
import java.util.Objects;

public class Grilla {
  private final Perfil perfil;
  private final PerfilRepository repoPerfiles;

  public Grilla(Perfil perfil, PerfilRepository repoPerfiles) {
    this.perfil = Objects.requireNonNull(perfil, "El perfil es obligatorio");
    this.repoPerfiles = Objects.requireNonNull(repoPerfiles, "El repositorio de perfiles es obligatorio");
  }

  public List<Perfil> obtenerSugerencias(List<Filtro> filtros, List<Tipo> tiposSeleccionados, int cantidad) {
    List<Filtro> filtrosAplicar = (filtros != null) ? filtros : List.of();
    List<Tipo> tiposAplicar = (tiposSeleccionados != null) ? tiposSeleccionados : List.of();
    perfil.registrarActividad();

    return repoPerfiles.buscarLosMasCercanosA(perfil, cantidad).stream()
        .filter(otroPerfil -> filtrosAplicar.stream().allMatch(f -> f.cumple(otroPerfil)))
        .filter(otro -> tiposAplicar.isEmpty() || tiposAplicar.stream().anyMatch(t -> t.cumple(otro)))
        .toList();
  }
}
