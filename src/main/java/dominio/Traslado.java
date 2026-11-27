package dominio;

import lombok.Getter;
import lombok.NoArgsConstructor;
import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Getter
@NoArgsConstructor
@Entity
@Table(name = "traslados")
public class Traslado {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @ManyToMany
  @JoinTable(name = "traslado_x_persona",
    joinColumns = @JoinColumn(name = "id_traslado"),
    inverseJoinColumns = @JoinColumn(name = "id_persona"))
  private List<Persona> personasATrasladar;
  @ManyToMany
  @JoinTable(name = "traslado_x_profesional_salud",
      joinColumns = @JoinColumn(name = "id_traslado"),
      inverseJoinColumns = @JoinColumn(name = "id_profesional"))
  private List<ProfesionalSalud> profesionalSalud;
  @ManyToMany
  @JoinTable(name = "traslado_x_estado",
      joinColumns = @JoinColumn(name = "id_traslado"),
      inverseJoinColumns = @JoinColumn(name = "id_estado"))
  @OrderColumn(name = "orden_creacion")
  private List<EstadoTraslado> estados;
  @ManyToOne
  @JoinColumn(name = "id_direccion_destino")
  private Direccion direccionDestino;
  @ManyToOne
  @JoinColumn(name = "id_direccion_origen")
  private Direccion direccionOrigen;
  @Embedded
  private Duracion duracion;
  @Column(name = "costo")
  private Double costo;
  @ManyToOne
  @JoinColumn(name = "id_vehiculo")
  private Vehiculo vehiculo;

  public Traslado(List<Persona> personasATrasladar, List<ProfesionalSalud> profesionalSalud,
                  Direccion direccionOrigen, Direccion direccionDestino,
                  Duracion duracion, Double costo, Vehiculo vehiculo) {
    this.personasATrasladar = new ArrayList<>(personasATrasladar);
    this.profesionalSalud = new ArrayList<>(profesionalSalud);
    this.estados = new ArrayList<>();
    this.direccionDestino = direccionDestino;
    this.direccionOrigen = direccionOrigen;
    this.duracion = duracion;
    this.costo = costo;
    this.vehiculo = vehiculo;
  }

  public void cambiarEstado(EstadoTraslado estadoNuevo) {
    this.estados.add(estadoNuevo);
  }
}
