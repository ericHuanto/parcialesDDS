package dominio;

import lombok.Getter;
import lombok.NoArgsConstructor;
import javax.persistence.*;
import java.time.LocalDate;

@Getter
@NoArgsConstructor
@Entity
@Table(name = "eventos_usuario")
public class EventoUsuario extends EventoAuditoria {
  @Column(name = "ocurrido_en")
  private LocalDate ocurridoEn;
  @Enumerated(EnumType.STRING)
  @Column(name = "tipo_evento")
  private TipoEventoUsuario tipoEvento;
  @Enumerated(EnumType.STRING)
  @Column(name = "ejecutor")
  private Ejecutor ejecutor;
  @Column(name = "url_ejecutor")
  private String urlEjecutor;

  public EventoUsuario(TipoEventoUsuario tipo, Ejecutor ejecutor, String url) {
    this.ocurridoEn = LocalDate.now();
    this.tipoEvento = tipo;
    this.ejecutor = ejecutor;
    this.urlEjecutor = url;
  }

}
