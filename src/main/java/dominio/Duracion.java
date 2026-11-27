package dominio;

import lombok.Getter;
import lombok.NoArgsConstructor;
import javax.persistence.Column;
import javax.persistence.Embeddable;
import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
@Embeddable
public class Duracion {
  @Column(name = "hora_inicio")
  private LocalDateTime horaInicio;
  @Column(name = "hora_llegada")
  private LocalDateTime horaLlegada;

  public Duracion(LocalDateTime horaInicio, Direccion origen, Direccion destino) {
    this.horaInicio = horaInicio;
    this.horaLlegada = horaInicio.plusMinutes(calcularTiempoLLegada(origen, destino));
  }

  //================== FUNCIONES AUXILIARES ====================
  private long calcularTiempoLLegada(Direccion origen, Direccion destino) {
    //Todo --> double tiempoEstimadoEnMins =  ServicioExterno.calcularTiempo(origen, destino);

    return 35;
  }
}
