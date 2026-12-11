package dominio;

import lombok.Getter;
import servicioexterno.nuestros.Localizador;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Objects;

@Getter
public class Usuario {
  private Ubicacion ubicacion;
  private LocalDateTime ultimaFechaUbicacion;
  private final Localizador localizador;
  private LocalDateTime ultimaFechaActividad;

  public Usuario(Localizador localizador) {
    this.ubicacion = null;
    this.ultimaFechaUbicacion = null;
    this.localizador = Objects.requireNonNull(localizador, "El localizador es obligatorio");
    this.ultimaFechaActividad = null;
  }

  public boolean tieneUbicacion() {
    return ubicacion!=null;
  }

  public void actualizarUbicacion() {
    this.ubicacion = this.localizador.localizar(this);
    this.ultimaFechaUbicacion = LocalDateTime.now();
  }

  public void actualizarFechaActividad() {
    this.ultimaFechaActividad = LocalDateTime.now();
  }

  public boolean tieneUbicacionDesactualizada() {
    LocalDateTime ahora = LocalDateTime.now();
    if (this.ultimaFechaUbicacion == null)
      return true;

    return Duration.between(this.ultimaFechaUbicacion, ahora).toMinutes() >= 5;
  }

  public boolean estaConectado() {
    LocalDateTime ahora = LocalDateTime.now();
    if (this.ultimaFechaActividad == null)
      return false;

    return Duration.between(this.ultimaFechaActividad, ahora).toMinutes() <= 10;
  }

  public Double distanciaA(Usuario otroUsuario) {
    return this.ubicacion.distanciaA(otroUsuario.getUbicacion());
  }

}
