package persistencia;

import dominio.Alerta;
import dominio.Perfil;

import java.util.ArrayList;
import java.util.List;

public class AlertaRepository {
  private static AlertaRepository INSTANCE = new AlertaRepository();
  private List<Alerta> alertas;

  private AlertaRepository() {
    this.alertas = new ArrayList<>();
  }

  public static AlertaRepository getInstancia() {
    return INSTANCE;
  }

  public void guardar(Alerta alerta) {
    if (this.alertas.contains(alerta)) {
      throw new RuntimeException("No se puede guardar la alerta, porque ya esta guardada");
    }
    this.alertas.add(alerta);
  }

  public List<Alerta> buscarAlertasEnElAlcanceDe(Perfil perfil) {
    if (!perfil.getUsuario().tieneUbicacion()) return List.of();

    return this.alertas.stream().filter(alerta -> alerta.estaDentroDelAlcance(perfil)).toList();
  }

  public void limpiar() { //Solo para los test
    this.alertas.clear();
  }
}
