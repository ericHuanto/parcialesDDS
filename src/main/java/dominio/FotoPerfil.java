package dominio;

import lombok.Getter;
import java.util.Objects;

@Getter
public class FotoPerfil {
  private String url;
  private EstadoFoto estado;

  public FotoPerfil(String url, ValidadorFotos validador) {
    this.url = Objects.requireNonNull(url, "La URL de la foto es obligatoria");
    this.estado = validador.evaluar(url);
  }

  public void aceptar() {
    if (!estaParaRevisionManual())
      throw new IllegalStateException("Solo se puede aceptar si la foto esta en revisión manual.");

    this.estado = EstadoFoto.ACEPTADA;
  }

  public void rechazar() {
    if (!estaParaRevisionManual())
      throw new IllegalStateException("Solo se puede rechazar si la foto esta en revisión manual.");

    this.estado = EstadoFoto.RECHAZADA;
  }

  public boolean estaAceptada() { return estado == EstadoFoto.ACEPTADA; }
  public boolean estaRechazada() { return estado == EstadoFoto.RECHAZADA; }
  public boolean estaParaRevisionManual() { return estado == EstadoFoto.A_REVISION_MANUAL; }
}
