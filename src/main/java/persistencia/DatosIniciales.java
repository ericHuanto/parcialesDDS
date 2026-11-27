package persistencia;

import dominio.*;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class DatosIniciales implements WithSimplePersistenceUnit {

  public static void init() {
    new DatosIniciales().iniciar();
  }

  private void iniciar() {
    EstadoTraslado pendiente = new EstadoTraslado("PENDIENTE");
    EstadoTraslado enCurso = new EstadoTraslado("EN_CURSO");
    EstadoTraslado finalizado = new EstadoTraslado("FINALIZADO");

    Direccion direccionOrigen = new Direccion("Av. Medrano", 951, "Almagro", new Ubicacion(-34.5986, -58.4201));
    Direccion direccionDestino = new Direccion("Av. Rivadavia", 4500, "Caballito", new Ubicacion(-34.6177, -58.4310));

    MedioContacto telegram = new Telegram("@1115465665");
    MedioContacto whatsapp = new Whatsapp("1155551111");
    MedioContacto correo = new Correo("paciente2@mail.com");
    MedioContacto whatsapp2 = new Whatsapp("112464598");

    Persona personaConfianza = new Persona("Laura", "Gomez", LocalDate.of(1985, 5, 10), "31000111", direccionOrigen, null, List.of(telegram));
    Persona paciente = new Persona("juan", "Lopez", LocalDate.of(1970, 8, 20), "10101010", direccionOrigen, personaConfianza, List.of(whatsapp));
    Persona paciente2 = new Persona("Carlos", "Perez", LocalDate.of(1950, 8, 20), "10101011", direccionOrigen, personaConfianza, List.of(whatsapp2, correo));

    Ambulancia ambulancia = new Ambulancia("Sprinter", "Mercedes", 2022, true, 2, true, 4);
    AptoMovilidadReducida vehiculoTodoTerreno = new AptoMovilidadReducida("Partner", "Peugeot", 2025, 2, 350.0, 1.8, 4);

    Enfermero enfermero = new Enfermero("Ana", "Lopez", 35111222, "Emergencias", "MN-1234", ambulancia);
    AcompanianteTerapeutico acompanante = new AcompanianteTerapeutico("Diego", "Ruiz", 36333444, "Cognitivo", TipoAcompañamiento.INDIVIDUAL, vehiculoTodoTerreno);

    enfermero.agregarApodo("angel guardian");
    acompanante.agregarApodo("rencoroso");
    acompanante.agregarApodo("El macho");

    Traslado traslado = new Traslado(List.of(paciente, paciente2), List.of(enfermero, acompanante), direccionOrigen, direccionDestino, new Duracion(LocalDateTime.now(), direccionOrigen, direccionDestino), 15000.0, ambulancia);

    traslado.cambiarEstado(pendiente);
    traslado.cambiarEstado(enCurso);

    beginTransaction();
    try {
      entityManager().persist(pendiente);
      entityManager().persist(enCurso);
      entityManager().persist(finalizado);
      entityManager().persist(direccionOrigen);
      entityManager().persist(direccionDestino);
      entityManager().persist(whatsapp);
      entityManager().persist(whatsapp2);
      entityManager().persist(correo);
      entityManager().persist(telegram);
      entityManager().persist(personaConfianza);
      entityManager().persist(paciente);
      entityManager().persist(paciente2);
      entityManager().persist(ambulancia);
      entityManager().persist(vehiculoTodoTerreno);
      entityManager().persist(enfermero);
      entityManager().persist(acompanante);
      entityManager().persist(traslado);
      commitTransaction();
    } catch (RuntimeException e) {
      rollbackTransaction();
      System.err.println("No se guardo los datos, por: " + e.getMessage());
    }


  }
}
