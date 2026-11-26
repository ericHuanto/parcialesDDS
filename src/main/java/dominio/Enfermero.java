package dominio;

import lombok.Getter;

@Getter
public class Enfermero extends ProfesionalSalud{
  private String especialidad;
  private String matricula;
  private Ambulancia ambulanciaAsignada;

  public Enfermero(String nombre, String apellido, int dni, String especialidad,
                   String matricula, Ambulancia ambulanciaAsignada) {
    super(nombre, apellido, dni);
    this.especialidad = especialidad;
    this.matricula = matricula;
    this.ambulanciaAsignada = ambulanciaAsignada;
  }
}
