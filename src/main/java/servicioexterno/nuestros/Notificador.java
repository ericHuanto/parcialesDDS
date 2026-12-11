package servicioexterno.nuestros;

import dominio.Usuario;

public interface Notificador {
  void enviarNotificacion(Usuario usuario, String mensaje);
}
