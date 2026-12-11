package dominio;

public class FiltroPorRangoPeso implements Filtro {
  private Double min;
  private Double max;

  public FiltroPorRangoPeso(Double min, Double max) {
    checkDatos(min, max);
    this.min = min;
    this.max = max;
  }

  @Override
  public Boolean cumple(Perfil perfil) {
    Double peso = perfil.getPesoKg();
    if (peso == null) return false;

    return (min == null || peso >= min) && (max == null || max >= peso);
  }

  //================== FUNCIONES AUXILIARES =========================
  private void checkDatos(Double min, Double max) {
    if (min == null && max == null)
      throw new IllegalArgumentException("Debe indicar al menos peso mínima o máxima.");

    if (min != null && max != null && min > max)
      throw new IllegalArgumentException("El minimo no puede ser mas grande que el máximo.");
  }
}
