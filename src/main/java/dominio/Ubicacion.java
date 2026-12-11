package dominio;

public class Ubicacion {
  private final double latitud;
  private final double longitud;

  public Ubicacion(double latitud, double longitud) {
    this.latitud = latitud;
    this.longitud = longitud;
  }

  public double distanciaA(Ubicacion otra) {
    double radioTierraKm = 6371.0;
    double dLat = Math.toRadians(otra.latitud - this.latitud);
    double dLon = Math.toRadians(otra.longitud - this.longitud);
    double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
        + Math.cos(Math.toRadians(this.latitud)) * Math.cos(Math.toRadians(otra.latitud))
        * Math.sin(dLon / 2) * Math.sin(dLon / 2);

    return radioTierraKm * 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
  }
}
