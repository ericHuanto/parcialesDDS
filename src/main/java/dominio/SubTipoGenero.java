package dominio;

import lombok.Getter;

@Getter
public enum SubTipoGenero {
  HOMBRE_CIS(TipoGenero.HOMBRE),
  HOMBRE_TRANS(TipoGenero.HOMBRE),
  MUJER_CIS(TipoGenero.MUJER),
  MUJER_TRANS(TipoGenero.MUJER),
  NO_BINARIO(TipoGenero.NO_BINARIO);

  private final TipoGenero tipoGenero;

  SubTipoGenero(TipoGenero tipo) {
    this.tipoGenero = tipo;
  }
}
