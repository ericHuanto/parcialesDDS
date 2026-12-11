package cron;

import dominio.Usuario;
import persistencia.PerfilRepository;

import java.util.List;

public class ActualizadorUbicaciones {
  public static void main(String[] args) {
    PerfilRepository repoPerfiles = PerfilRepository.getInstancia();

    List<Usuario> usuarios = repoPerfiles.buscarUsuariosConUbicacionDesactualizada();
    usuarios.forEach(u -> u.actualizarUbicacion());
  }
}
