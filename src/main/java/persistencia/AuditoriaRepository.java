package persistencia;

import dominio.EventoAuditoria;
import dominio.EventoPostulacion;
import dominio.EventoUsuario;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AuditoriaRepository implements WithSimplePersistenceUnit {
  private static final AuditoriaRepository INSTANCE = new AuditoriaRepository();

  private AuditoriaRepository() { }

  public static AuditoriaRepository getInstancia() {
    return INSTANCE;
  }

  public void guardar(EventoAuditoria evento) {
    if (evento.getId() != null) {
      throw new RuntimeException("No se puede guardar: El Evento ya tiene un ID asignado (ya existe).");
    }
    entityManager().persist(evento);
  }

  public List<EventoAuditoria> buscarLosUltimosXMeses(Integer cantMeses) {
    // como no tengo un mismo atributo en común de fecha en las clases hijas para poder hacer una sola consulta
    List<EventoAuditoria> todos = new ArrayList<>();
    LocalDateTime desde = LocalDateTime.now().minusMonths(cantMeses);

    List<EventoPostulacion> eventosPostulacion = entityManager()
        .createQuery("SELECT e FROM EventoPostulacion e WHERE e.actualizadoEn >= :desde", EventoPostulacion.class)
        .setParameter("desde", desde.toLocalDate())
        .getResultList();

    List<EventoUsuario> eventosUsuario = entityManager()
        .createQuery("SELECT e FROM EventoUsuario e WHERE e.ocurridoEn >= :desde", EventoUsuario.class)
        .setParameter("desde", desde)
        .getResultList();

    todos.addAll(eventosPostulacion);
    todos.addAll(eventosUsuario);

    return todos;
  }
}
