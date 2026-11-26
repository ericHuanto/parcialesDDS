package dominio;

import java.util.List;

public class Traslado {
  private List<Persona> personasATrasladar;
  private List<ProfesionalSalud> profesionalSalud;
  private List<EstadoTraslado> estados;
  private Direccion direccionDestino;
  private Direccion direccionOrigen;
  private Duracion tiempoLlegada;
  private Double costo;
  private Vehiculo vehiculo;

  public Traslado(List<Persona> personasATrasladar, List<ProfesionalSalud> profesionalSalud,
                  List<EstadoTraslado> estados, Direccion direccionDestino, Direccion direccionOrigen,
                  Duracion tiempoLlegada, Double costo, Vehiculo vehiculo) {
    this.personasATrasladar = personasATrasladar;
    this.profesionalSalud = profesionalSalud;
    this.estados = estados;
    this.direccionDestino = direccionDestino;
    this.direccionOrigen = direccionOrigen;
    this.tiempoLlegada = tiempoLlegada;
    this.costo = costo;
    this.vehiculo = vehiculo;
  }
}
