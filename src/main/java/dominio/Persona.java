package dominio;

import lombok.Getter;
import lombok.NoArgsConstructor;
import javax.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Getter
@NoArgsConstructor
@Entity
@Table(name = "personas")
public class Persona {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @Column(name = "nombre")
  private String nombre;
  @Column(name = "apellido")
  private String apellido;
  @Column(name = "fecha_nacimiento")
  private LocalDate fechaNacimiento;
  @Column(name = "dni")
  private String dni;
  @ManyToOne
  @JoinColumn(name = "id_direccion")
  private Direccion direccion;
  @ManyToOne
  @JoinColumn(name = "id_persona_confianza")
  private Persona personaConfianza;
  @OneToMany
  @JoinColumn(name = "id_persona")
  private List<MedioContacto> contactos;

  public Persona(String nombre, String apellido, LocalDate fechaNacimiento, String dni,
                 Direccion direccion, Persona personaConfianza, List<MedioContacto> contactos) {
    this.nombre = nombre;
    this.apellido = apellido;
    this.fechaNacimiento = fechaNacimiento;
    this.dni = dni;
    this.direccion = direccion;
    this.personaConfianza = personaConfianza;
    this.contactos = contactos;
  }
}
