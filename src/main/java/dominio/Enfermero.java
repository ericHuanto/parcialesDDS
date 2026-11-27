package dominio;

import lombok.Getter;
import lombok.NoArgsConstructor;
import javax.persistence.*;

@Getter
@NoArgsConstructor
@Entity
@Table(name = "enfermeros")
@PrimaryKeyJoinColumn(name = "id_enfermero") //<--- opcional
public class Enfermero extends ProfesionalSalud {
  @Column(name = "especialidad")
  private String especialidad;
  @Column(name = "matricula")
  private String matricula;
  @ManyToOne
  @JoinColumn(name = "id_vehiculo_ambulancia")
  private Ambulancia ambulanciaAsignada;

  public Enfermero(String nombre, String apellido, int dni, String especialidad,
                   String matricula, Ambulancia ambulanciaAsignada) {
    super(nombre, apellido, dni);
    this.especialidad = especialidad;
    this.matricula = matricula;
    this.ambulanciaAsignada = ambulanciaAsignada;
  }
}
