package dominio;

import lombok.Getter;
import lombok.Setter;
import persistencia.AlertaRepository;
import servicioexterno.nuestros.Notificador;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Getter
public class Perfil {
  @Setter private String nombre;
  @Setter private LocalDate fechaNacimiento;
  private FotoPerfil foto;
  @Setter private Double alturaMts;
  @Setter private Double pesoKg;
  @Setter private Genero genero;
  private ValidadorFotos validadorFotos;
  private Usuario usuario;
  private Notificador notificador;
  private List<Tipo> misTipos;
  private AlertaRepository repoAlertas;

  public Perfil(String nombre, LocalDate fechaNacimiento, String fotoUrl, Double alturaMts, Double pesoKg, Genero genero,
                ValidadorFotos validadorDeFotos, Usuario usuario, Notificador notificador, AlertaRepository repoAlertas) {
    this.nombre = nombre;
    this.fechaNacimiento = fechaNacimiento;
    this.foto = (fotoUrl != null)? new FotoPerfil(fotoUrl, validadorDeFotos) : null;
    this.alturaMts = alturaMts;
    this.pesoKg = pesoKg;
    this.genero = genero;
    this.validadorFotos = Objects.requireNonNull(validadorDeFotos, "El validador de fotos es obligatorio");
    this.usuario = Objects.requireNonNull(usuario, "El usuario es obligatorio");
    this.notificador = Objects.requireNonNull(notificador, "El notificador es obligatorio");
    this.misTipos = new ArrayList<>();
    this.repoAlertas = Objects.requireNonNull(repoAlertas, "El repositorio de alertas es obligatorio");

    if (this.foto != null)
      notificarResultadoFoto();
  }

  public Integer getEdad() {
    return (fechaNacimiento != null) ? Period.between(fechaNacimiento, LocalDate.now()).getYears() : null;
  }

  public void setFoto(String fotoUrl) {
    this.foto = new FotoPerfil(fotoUrl, validadorFotos);
    registrarActividad();
    notificarResultadoFoto();
  }

  public boolean tieneFotoAdecuada() {
    return this.foto != null && this.foto.estaAceptada();
  }

  public void aceptarFoto() {
    if(this.foto == null)
      throw new IllegalArgumentException("El perfil no tiene foto cargada.");

    this.foto.aceptar();
    notificador.enviarNotificacion(usuario, "Tu foto de perfil fue aceptada por moderación.");
  }

  public void rechazarFoto() {
    if(this.foto == null)
      throw new IllegalArgumentException("El perfil no tiene foto cargada.");

    this.foto.rechazar();
    notificador.enviarNotificacion(usuario, "Tu foto de perfil fue rechazada por moderación.");
  }

  public void agregarTipo(Tipo tipo) {
    this.misTipos.add(tipo);
    registrarActividad();
  }

  public boolean tieneFotoParaRevisionManual() {
    return foto != null && foto.estaParaRevisionManual();
  }

  public void registrarActividad() {
    boolean estabaConectado = usuario.estaConectado();
    usuario.actualizarFechaActividad();
    usuario.actualizarUbicacion();

    if (!estabaConectado) {
      List<Alerta> alertasADisparar = repoAlertas.buscarAlertasEnElAlcanceDe(this).stream()
          .filter(alerta -> alerta.debeDispararsePara(this))
          .toList();

      alertasADisparar.forEach(a -> a.avisar(this.nombre));
    }
  }

  //================== FUNCIONES AUXILIARES =========================
  private void notificarResultadoFoto() {
    if (this.foto.estaAceptada()) {
      this.notificador.enviarNotificacion(this.usuario, "Tu foto de perfil fue aceptada.");
    } else if (this.foto.estaRechazada()) {
      this.notificador.enviarNotificacion(this.usuario, "Tu foto de perfil fue rechazada.");
    }
  }
}
