package dominio;

import servicioexterno.deterceros.VerifyGPT;

public class ValidadorFotos {
  private final VerifyGPT verificador; //Como es un servicio externo que no fue hecho por nuestro equipo lo mejor es usar un adapter.

  public ValidadorFotos(VerifyGPT verifyGPT) {
    this.verificador = verifyGPT;
  }

  public EstadoFoto evaluar(String urlFoto) {
    double puntaje = verificador.rateContentSafety(urlFoto);
    if (puntaje > 70.0) return EstadoFoto.ACEPTADA;
    if (puntaje < 30.0) return EstadoFoto.RECHAZADA;
    return EstadoFoto.A_REVISION_MANUAL;
  }

}
