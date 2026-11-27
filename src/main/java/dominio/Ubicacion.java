package dominio;

import lombok.Getter;
import lombok.NoArgsConstructor;
import javax.persistence.Column;
import javax.persistence.Embeddable;

@Getter
@NoArgsConstructor
@Embeddable
public class Ubicacion {
  @Column(name = "coordenada_x")
  private Double coordenadaX;
  @Column(name = "coordenada_y")
  private Double coordenadaY;

  public Ubicacion(Double coordenadaX, Double coordenadaY) {
    this.coordenadaX = coordenadaX;
    this.coordenadaY = coordenadaY;
  }
}
