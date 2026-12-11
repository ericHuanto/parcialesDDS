package dominio;

import lombok.Getter;
import servicioexterno.nuestros.Notificador;
import java.util.Objects;

@Getter
public class Alerta {
  private Perfil duenio;
  private Tipo motivo;
  private double alcanceKm;
  private Notificador notificador;

  public Alerta(Perfil duenio, Tipo tipo, double distanciaKm, Notificador notificador) {
    checkDatos(duenio, tipo, distanciaKm, notificador);
    this.duenio = duenio;
    this.motivo = tipo;
    this.alcanceKm = distanciaKm;
    this.notificador = notificador;
  }

  public boolean estaDentroDelAlcance(Perfil otroPerfil) {
    Ubicacion ubicacionDuenio = duenio.getUsuario().getUbicacion();
    Ubicacion ubicacionOtro = otroPerfil.getUsuario().getUbicacion();
    if (ubicacionDuenio == null || ubicacionOtro == null) {
      return false;
    }
    return alcanceKm > ubicacionDuenio.distanciaA(ubicacionOtro);
  }

  public boolean debeDispararsePara(Perfil recienConectado) {
    return !duenio.equals(recienConectado)
        && estaDentroDelAlcance(recienConectado)
        && this.motivo.cumple(recienConectado);
  }

  public void avisar(String nombre) {
    notificador.enviarNotificacion(duenio.getUsuario(),"Se conectó " + nombre + " cerca tuyo, motivo de la alerta: " + motivo.getNombre());
  }

  //================ FUNCIONES AUXILIARES ======================
  private void checkDatos(Perfil duenio, Tipo tipo, double distanciaKm, Notificador notificador) {
    Objects.requireNonNull(duenio, "El perfil dueño es obligatorio");
    Objects.requireNonNull(tipo, "El tipo es obligatorio");
    Objects.requireNonNull(notificador, "El notificador es obligatorio");
    if (distanciaKm <= 0 || distanciaKm >= 3.0) {
      throw new IllegalArgumentException("El alcance de la alerta debe ser mayor a 0 y menor a 3 km.");
    }
  }
}
