package dominio;

import lombok.Getter;
import lombok.NoArgsConstructor;
import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Getter
@NoArgsConstructor
@Entity
@Table(name = "profesionales_salud")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class ProfesionalSalud {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @Column(name = "nombre")
  private String nombre;
  @Column(name = "apellido")
  private String apellido;
  @Column(name = "dni")
  private Integer dni;
  @ElementCollection
  @CollectionTable(
      name = "profesional_apodos",
      joinColumns = @JoinColumn(name = "id_profesional"))
  @Column(name = "apodo")
  private List<String> apodos;

  public ProfesionalSalud(String nombre, String apellido, Integer dni) {
    this.nombre = nombre;
    this.apellido = apellido;
    this.dni = dni;
    this.apodos = new ArrayList<>();
  }

  public void agregarApodo(String apodo) {
    this.apodos.add(apodo);
  }
}
