package dominio;

public class FiltroPorRangoAltura implements Filtro {
  private Double min;
  private Double max;

  public FiltroPorRangoAltura(Double min, Double max) {
    checkDatos(min, max);
    this.min = min;
    this.max = max;
  }

  @Override
  public Boolean cumple(Perfil perfil) {
    Double altura = perfil.getAlturaMts();
    if (altura == null) return false;

    return (min == null || altura >= min) && (max == null || max >= altura);
  }

  //================== FUNCIONES AUXILIARES =========================
  private void checkDatos(Double min, Double max) {
    if (min == null && max == null)
      throw new IllegalArgumentException("Debe indicar al menos altura mínima o máxima.");

    if (min != null && max != null && min > max)
      throw new IllegalArgumentException("El minimo no puede ser mas grande que el máximo.");
  }
}
