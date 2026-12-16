package persistencia;

import dominio.*;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class DatosIniciales implements WithSimplePersistenceUnit {

  public static void Init() {
    new DatosIniciales().run();
  }

  public void run() {
    Usuario convocante = new Usuario("Universidad Nacional", LocalDate.of(1990, 5, 10), true, Pais.ARGENTINA);
    Usuario postulante = new Usuario("Juan Perez", LocalDate.of(2000, 8, 20), false, Pais.ARGENTINA);

    //Convocatorias
    ModalidadConvocatoria permanente = new VentanillaPermanente();
    ModalidadConvocatoria conVencimiento = new ConVencimiento(LocalDateTime.now().minusDays(10), LocalDateTime.now().plusDays(20));
    Convocatoria convPublica = new ConvocatoriaPublica("Beca Investigacion", "Convocatoria abierta", conVencimiento, convocante);
    Convocatoria convPrivada = new ConvocatoriaPrivada("Proyecto Interno", "Solo invitados", permanente, convocante);
    Convocatoria convHibrida = new ConvocatoriaHibrida("Proyecto Investigacion", "Para todo aquel interesado", permanente, convocante);

    //Eventos
    EventoPostulacion evPostAntiguo = new EventoPostulacion(convocante, "Paso a revision", "EVALUADOR");
    EventoPostulacion evPostReciente = new EventoPostulacion(convocante, "Evento fuera de rango", "ADMIN");
    evPostAntiguo.setFechaActualizado(LocalDateTime.now().minusMonths(2));
    EventoUsuario evUsuario = new EventoUsuario(TipoEventoUsuario.LOGOUT, Ejecutor.SISTEMA_EXTERNO, "C/jobs/cerradorSesion.jar");

    beginTransaction();
    try {
      entityManager().persist(convocante);
      entityManager().persist(postulante);
      entityManager().persist(permanente);
      entityManager().persist(conVencimiento);
      entityManager().persist(convPublica);
      entityManager().persist(convPrivada);
      entityManager().persist(convHibrida);
      entityManager().persist(evPostAntiguo);
      entityManager().persist(evPostReciente);
      entityManager().persist(evUsuario);
      commitTransaction();
    } catch (Exception e) {
      e.printStackTrace();
      System.err.println("No se pudo guardar en la base de dato");
      rollbackTransaction();
    }
  }

}
