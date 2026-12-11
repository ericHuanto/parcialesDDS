package servicioexterno.nuestros;

import dominio.Ubicacion;
import dominio.Usuario;

public interface Localizador {
  Ubicacion localizar(Usuario usuario);
}
