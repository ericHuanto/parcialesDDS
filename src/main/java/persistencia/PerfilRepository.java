package persistencia;

import dominio.Perfil;
import dominio.Usuario;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class PerfilRepository {
  private static PerfilRepository INSTANCE = new PerfilRepository();
  private final List<Perfil> perfiles;

  private PerfilRepository() {
    this.perfiles = new ArrayList<>();
  }

  public static PerfilRepository getInstancia() {
    return INSTANCE;
  }

  public void guardar(Perfil perfil) {
    if (this.perfiles.contains(perfil))
      throw new RuntimeException("No se puede guardar el perfil porque ya esta guardado");

    this.perfiles.add(perfil);
  }

  public List<Perfil> buscarConFotoARevisar() {
    return perfiles.stream()
        .filter(Perfil::tieneFotoParaRevisionManual)
        .toList();
  }

  public List<Perfil> buscarLosMasCercanosA(Perfil solicitante, int limite) {
    Usuario usuarioSolicitante = solicitante.getUsuario();
    if (!usuarioSolicitante.tieneUbicacion())
      return List.of();

    return this.perfiles.stream()
        .filter(p -> !p.equals(solicitante))
        .filter(p -> p.getUsuario().tieneUbicacion())
        .sorted(Comparator.comparingDouble(p -> usuarioSolicitante.distanciaA(p.getUsuario())))
        .limit(limite)
        .toList();
  }

  public List<Usuario> buscarUsuariosConUbicacionDesactualizada() { //ver si es mejor tener esto aca, o tener un repo de usuarios, como aca la relación es 1 a 1.
    return perfiles.stream()
        .map(Perfil::getUsuario)
        .filter(Usuario::tieneUbicacionDesactualizada)
        .toList();
  }

  public void limpiar() { //Solo para los test
    perfiles.clear();
  }
}
