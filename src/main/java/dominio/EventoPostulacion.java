package dominio;

import lombok.Getter;
import lombok.NoArgsConstructor;
import javax.persistence.*;
import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
@Entity
@Table(name = "eventos_postulacion")
public class EventoPostulacion extends EventoAuditoria {
  @Column(name = "actualizado_en")
  private LocalDateTime actualizadoEn;
  @ManyToOne
  @JoinColumn(name = "id_usuario")
  private Usuario actualizadoPor;
  @Column(name = "descripcion")
  private String descripcion;
  @Column(name = "rol_actualizador")
  private String rolActualizador;

  public EventoPostulacion(Usuario usuario, String descripcion, String rol) {
    this.actualizadoEn = LocalDateTime.now();
    this.actualizadoPor = usuario;
    this.descripcion = descripcion;
    this.rolActualizador = rol;
  }

  public void setFechaActualizado(LocalDateTime nuevaFecha) {
    this.actualizadoEn = nuevaFecha;
  }

}
