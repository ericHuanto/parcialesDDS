package dominio;

import lombok.Getter;
import java.time.LocalDate;
import java.util.List;

@Getter
public class Persona {
  private String nombre;
  private String apellido;
  private LocalDate fechaNacimiento;
  private String dni;
  private Direccion direccion;
  private Persona personaConfianza;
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
