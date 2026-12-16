package dominio;

import lombok.Getter;
import lombok.NoArgsConstructor;
import javax.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@NoArgsConstructor
@Entity
@Table(name = "usuarios")
public class Usuario {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @Column(name = "nombre_completo")
  private String nombreCompleto;
  @Column(name = "fecha_nacimiento")
  private LocalDate fechaNacimiento;
  @Column(name = "es_institucion")
  private Boolean esInstitucion;
  @OneToMany
  @JoinColumn(name = "id_usuario")
  private List<EventoUsuario> eventosUsuarios;
  @Enumerated(EnumType.STRING)
  @Column(name = "nacionalidad")
  private Pais nacionalidad;

  public Usuario(String nombreCompleto, LocalDate fechaNacimiento, Boolean esInstitucion, Pais nacionalidad) {
    this.nombreCompleto = nombreCompleto;
    this.fechaNacimiento = fechaNacimiento;
    this.esInstitucion = esInstitucion;
    this.eventosUsuarios = new ArrayList<>();
    this.nacionalidad = nacionalidad;
  }

  /*
   * metodos
   */
}
