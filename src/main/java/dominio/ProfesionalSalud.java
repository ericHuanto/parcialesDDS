package dominio;

public abstract class ProfesionalSalud {
  private String nombre;
  private String apellido;
  private Integer dni;

  public ProfesionalSalud(String nombre, String apellido, Integer dni) {
    this.nombre = nombre;
    this.apellido = apellido;
    this.dni = dni;
  }
}
