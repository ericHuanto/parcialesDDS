package dominio;

import java.time.LocalDate;

public class Duracion {
  private LocalDate horaInicio;
  private LocalDate horaLlegada;

  public Duracion(LocalDate horaInicio, LocalDate horaLlegada) {
    this.horaInicio = horaInicio;
    this.horaLlegada = horaLlegada;
  }

  public Double calcularDuracion(Traslado traslado) {
    //todo
    return 0.0;
  }
}
