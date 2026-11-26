package dominio;

import lombok.Getter;

@Getter
public class AcompañanteTerapeutico extends ProfesionalSalud{
  private String enfoqueTerapeutico;
  private TipoAcompañamiento tipoAcompañamiento;
  private AptoMovilidadReducida vehiculoAsociado;

  public AcompañanteTerapeutico(String nombre, String apellido, Integer dni, String enfoqueTerapeutico,
                                TipoAcompañamiento tipoAcompañamiento, AptoMovilidadReducida vehiculoAsociado) {
    super(nombre, apellido, dni);
    this.enfoqueTerapeutico = enfoqueTerapeutico;
    this.tipoAcompañamiento = tipoAcompañamiento;
    this.vehiculoAsociado = vehiculoAsociado;
  }
}
