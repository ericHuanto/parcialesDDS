package dominio;

public class FiltroPorRangoEdad implements Filtro {
  private Integer min;
  private Integer max;

  public FiltroPorRangoEdad(Integer min, Integer max) {
    checkDatos(min, max);
    this.min = min;
    this.max = max;
  }

  @Override
  public Boolean cumple(Perfil perfil) {
    Integer edad = perfil.getEdad();
    if (edad == null) return false;
    return (min == null || edad >= min) && (max == null || max >= edad);
  }

  //================== FUNCIONES AUXILIARES =========================
  private void checkDatos(Integer min, Integer max) {
    if (min == null && max == null)
      throw new IllegalArgumentException("Debe indicar al menos edad mínima o máxima.");

    if (min != null && max != null && min > max)
      throw new IllegalArgumentException("El minimo no puede ser mas grande que el máximo.");
  }
}
