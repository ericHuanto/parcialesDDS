package dominio;

import lombok.Getter;

import java.util.List;

@Getter
public class RecomendadorProfesional {
  private List<ProfesionalSalud> storeProfesionales;

  public RecomendadorProfesional(List<ProfesionalSalud> profesionales) {
    this.storeProfesionales = profesionales;
  }

  public ProfesionalSalud generarRecomendacion(Persona persona) {
    //todo
    return null;
  }
}
