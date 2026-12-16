package dominio;

import lombok.Getter;
import lombok.NoArgsConstructor;
import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
@Entity
@DiscriminatorValue("con_vencimiento")
public class ConVencimiento extends ModalidadConvocatoria {
  @Column(name = "fecha_inicio")
  private LocalDateTime fechaInicio;
  @Column(name = "fecha_fin")
  private LocalDateTime fechaFin;

  public ConVencimiento(LocalDateTime inicio, LocalDateTime fin) {
    this.fechaInicio = inicio;
    this.fechaFin = fin;
  }

}
