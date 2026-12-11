import dominio.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import persistencia.AlertaRepository;
import persistencia.PerfilRepository;
import servicioexterno.deterceros.VerifyGPT;
import servicioexterno.nuestros.Localizador;
import servicioexterno.nuestros.Notificador;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class TestIntegrador {
  VerifyGPT verifyGPT;
  Localizador localizador;
  Notificador notificador;
  AlertaRepository repoAlertas;
  PerfilRepository repoPerfiles;
  ValidadorFotos validador;
  Usuario usuarioEric;
  Usuario usuarioElizabet;
  Usuario usuarioBrian;
  Usuario usuarioYenifer;
  Usuario usuarioNuevo1;
  Usuario usuarioNuevo2;
  Perfil eric;
  Perfil elizabet;
  Perfil brian;
  Perfil yenifer;
  Ubicacion ubicacionCasa;
  Ubicacion a500m;
  Ubicacion a1km;
  Ubicacion a2km;
  Filtro mujeres;
  Filtro mayores;
  Filtro altas;
  Filtro gorditas;
  Filtro conFoto;
  Filtro conectado;
  Tipo mujeresMayoresEdad;

  @BeforeEach
  void configuracionInicial() {
    //Servicios externos
    verifyGPT = mock(VerifyGPT.class);
    localizador = mock(Localizador.class);
    notificador = mock(Notificador.class);
    //Funcionamiento externo mockeado
    when(verifyGPT.rateContentSafety("C/usuarios/perfiles/foto_buena.jpg")).thenReturn(85.0);
    when(verifyGPT.rateContentSafety("C/usuarios/perfiles/foto_mala.jpg")).thenReturn(20.0);
    when(verifyGPT.rateContentSafety("C/usuarios/perfiles/foto_media.jpg")).thenReturn(50.0);
    //Repositorios
    repoAlertas = AlertaRepository.getInstancia();
    repoPerfiles = PerfilRepository.getInstancia();
    //adapter de servicio externo
    validador = new ValidadorFotos(verifyGPT);
    //Usuarios
    usuarioEric = new Usuario(localizador);
    usuarioElizabet = new Usuario(localizador);
    usuarioBrian = new Usuario(localizador);
    usuarioYenifer = new Usuario(localizador);
    usuarioNuevo1 = new Usuario(localizador);
    usuarioNuevo2 = new Usuario(localizador);
    //Perfiles
    eric = new Perfil("Eric", LocalDate.of(1995, 4, 29), "C/usuarios/perfiles/foto_buena.jpg", 1.70, 75.0, new Genero(SubTipoGenero.HOMBRE_CIS, null), validador, usuarioEric, notificador, repoAlertas);
    elizabet = new Perfil("Elizabet", LocalDate.of(1990, 8, 15), "C/usuarios/perfiles/foto_buena.jpg", 1.68, 64.0, new Genero(SubTipoGenero.MUJER_CIS, null), validador, usuarioElizabet, notificador, repoAlertas);
    brian = new Perfil("Brian", LocalDate.of(2008, 12, 10), "C/usuarios/perfiles/foto_buena.jpg", 1.78, 70.0, new Genero(SubTipoGenero.MUJER_TRANS, null), validador, usuarioBrian, notificador, repoAlertas);
    yenifer = new Perfil("Yenifer", LocalDate.of(2010, 4, 25), "C/usuarios/perfiles/foto_buena.jpg", 1.55, 62.4, new Genero(SubTipoGenero.MUJER_CIS, null), validador, usuarioYenifer, notificador, repoAlertas);
    //Ubicaciones
    ubicacionCasa = new Ubicacion(-34.638241, -58.506960); //mi casa
    a500m = new Ubicacion(-34.633750, -58.506960); //de mi casa
    a1km = new Ubicacion(-34.638241, -58.496040); //de mi casa
    a2km = new Ubicacion(-34.656210, -58.506960	); //de mi casa
    //Funcionamiento externo de nuestro equipo, mockeada.
    when(localizador.localizar(usuarioEric)).thenReturn(ubicacionCasa);
    when(localizador.localizar(usuarioElizabet)).thenReturn(a500m);
    when(localizador.localizar(usuarioBrian)).thenReturn(a1km);
    when(localizador.localizar(usuarioYenifer)).thenReturn(a2km);
    when(localizador.localizar(usuarioNuevo1)).thenReturn(ubicacionCasa);
    //Filtros
    mujeres = new FiltroPorGenero(TipoGenero.MUJER);
    mayores = new FiltroPorRangoEdad(18, null);
    altas = new FiltroPorRangoAltura(1.65, 2.10);
    gorditas = new FiltroPorRangoPeso(60.0, 100.0);
    conFoto = new FiltroPorFoto(true);
    conectado = new FiltroPorConectado(true);
    //Tipos
    mujeresMayoresEdad = new Tipo("Mujeres mayores de edad", List.of(new FiltroPorGenero(TipoGenero.MUJER), new FiltroPorRangoEdad(18, null)));
    //Acciones
    repoPerfiles.guardar(eric);
    repoPerfiles.guardar(elizabet);
    repoPerfiles.guardar(brian);
    repoPerfiles.guardar(yenifer);
  }

  @AfterEach
  void limpiarRepositoriosYmocks() {
    repoAlertas.limpiar();
    repoPerfiles.limpiar();
    //clearInvocations(notificador);
  }

  @Test
  @DisplayName("Req 1: Como persona usuaria de Findr, deseo poder crear mi perfil con mi edad, foto, altura, peso y género.")
  void requerimiento1() {
    Perfil nuevo = new Perfil(null, LocalDate.of(2001, 12, 10), "C/usuarios/perfiles/foto_buena.jpg", 1.70, 75.0, new Genero(SubTipoGenero.HOMBRE_CIS, null), validador, usuarioNuevo1, notificador, repoAlertas);

    assertEquals(25, nuevo.getEdad());
  }

  @Test
  @DisplayName("Req 2: Como stakeholder de Findr, deseo que las fotos de los perfiles sean automáticamente aceptadas o rechazadas, cuando sea posible.")
  void requerimiento2() {
    FotoPerfil fotoAceptada = new FotoPerfil("C/usuarios/perfiles/foto_buena.jpg", validador);
    FotoPerfil fotoRechazada = new FotoPerfil("C/usuarios/perfiles/foto_mala.jpg", validador);
    FotoPerfil fotoRevision = new FotoPerfil("C/usuarios/perfiles/foto_media.jpg", validador);

    assertEquals(EstadoFoto.ACEPTADA, fotoAceptada.getEstado());
    assertEquals(EstadoFoto.RECHAZADA, fotoRechazada.getEstado());
    assertEquals(EstadoFoto.A_REVISION_MANUAL, fotoRevision.getEstado());
  }

  @Test
  @DisplayName("Req 3: Como persona moderadora de Findr, deseo poder aceptar o rechazar manualmente las fotos que no pudieron ser moderadas automáticamente")
  void requerimiento3() {
    FotoPerfil fotoRevision = new FotoPerfil("C/usuarios/perfiles/foto_media.jpg", validador);
    assertEquals(EstadoFoto.A_REVISION_MANUAL, fotoRevision.getEstado());

    fotoRevision.aceptar();
    assertEquals(EstadoFoto.ACEPTADA, fotoRevision.getEstado());
  }

  @Test
  @DisplayName("Req 4: Como persona usuaria de Findr, deseo recibir una notificación cada vez que mi foto es aceptada o rechazada")
  void requerimiento4() {
    //usuario que envia la foto al momento de crear su perfil
    Perfil nuevo1 = new Perfil(null, null, "C/usuarios/perfiles/foto_mala.jpg", null, null, null, validador, usuarioNuevo1, notificador, repoAlertas);
    //usuario que envia la foto después de crear su perfil
    Perfil nuevo2 = new Perfil(null, null, null, null, null, null, validador, usuarioNuevo2, notificador, repoAlertas);
    nuevo2.setFoto("C/usuarios/perfiles/foto_buena.jpg");

    verify(notificador).enviarNotificacion(eq(usuarioNuevo1), contains("rechazada"));
    verify(notificador).enviarNotificacion(eq(usuarioNuevo2), contains("aceptada"));
  }

  @Test
  @DisplayName("Req 5: Como persona usuaria, deseo poder ver en la grilla los 100 perfiles más cercanos a mí.")
  void requerimiento5() {
    usuarioBrian.actualizarUbicacion(); //Le damos una ubicacion
    usuarioYenifer.actualizarUbicacion(); //Le damos una ubicacion
    usuarioEric.actualizarUbicacion(); //Le damos una ubicacion
    usuarioElizabet.actualizarUbicacion(); //Le damos una ubicacion

    Grilla grillaEric = new Grilla(eric, repoPerfiles);
    List<Perfil> sugerencias = grillaEric.obtenerSugerencias(null, null, 100);

    assertEquals(3, sugerencias.size());
    assertEquals(List.of(elizabet, brian, yenifer), sugerencias);
  }

  @Test
  @DisplayName("Req 6:  Como persona usuaria, deseo poder filtrar los perfiles de la grilla según género, rango etario, rango de altura, rango de peso, ausencia o presencia de foto y estado de conexión de los mismos.")
  void requerimiento6() {
    usuarioBrian.actualizarUbicacion(); //Le damos una ubicacion
    usuarioYenifer.actualizarUbicacion(); //Le damos una ubicacion
    usuarioEric.actualizarUbicacion(); //Le damos una ubicacion
    usuarioElizabet.actualizarUbicacion(); //Le damos una ubicacion

    Grilla grillaEric = new Grilla(eric, repoPerfiles);
    List<Perfil> sugerencias = grillaEric.obtenerSugerencias(List.of(mujeres, mayores, altas, gorditas, conFoto), null, 100);

    assertEquals(2, sugerencias.size());
    assertEquals(List.of(elizabet, brian), sugerencias);
  }

  @Test
  @DisplayName("Req 7: Como persona usuaria, deseo poder crear y guardar 'Mis Tipos' combinando uno o más filtros.")
  void requerimiento7() {
    Tipo mujeresFlacas = new Tipo("Mujeres menos de 65", List.of(new FiltroPorGenero(TipoGenero.MUJER), new FiltroPorRangoPeso(null, 65.0)));
    eric.agregarTipo(mujeresFlacas);

    assertEquals(1, eric.getMisTipos().size());
    assertEquals(List.of(mujeresFlacas), eric.getMisTipos());
  }

  @Test
  @DisplayName("Req 8: Como persona usuaria, deseo poder filtrar la grilla seleccionando uno o más de Mis Tipos.")
  void requerimiento8() {
    usuarioBrian.actualizarUbicacion(); //Le damos una ubicacion
    usuarioYenifer.actualizarUbicacion(); //Le damos una ubicacion
    usuarioEric.actualizarUbicacion(); //Le damos una ubicacion
    usuarioElizabet.actualizarUbicacion(); //Le damos una ubicacion

    Tipo mujeresFlacas = new Tipo("Mujeres menos de 65kg", List.of(new FiltroPorGenero(TipoGenero.MUJER), new FiltroPorRangoPeso(null, 65.0)));
    Tipo mayoresDe20 = new Tipo("Mayores de 20", List.of(new FiltroPorRangoEdad(19, null)));

    Grilla grillaYenifer = new Grilla(yenifer, repoPerfiles);

    List<Perfil> sugerenciasA = grillaYenifer.obtenerSugerencias(null, List.of(mujeresFlacas), 100);
    assertEquals(List.of(elizabet), sugerenciasA);

    List<Perfil> sugerenciasB = grillaYenifer.obtenerSugerencias(null, List.of(mujeresFlacas, mayoresDe20), 100);
    // Tiene que devolver a quienes cumplan AL MENOS UNO de los dos tipos (OR)
    assertEquals(List.of(eric, elizabet), sugerenciasB);
  }

  @Test
  @DisplayName("Req 9: Como sistema, deseo que los perfiles puedan aparecer como conectados o inactivos según su última actividad.")
  void requerimiento9() {
    // Recién creado, sin actividad registrada -> inactivo
    assertFalse(usuarioEric.estaConectado());
    assertFalse(usuarioEric.tieneUbicacion());

    // Después de hacer alguna actividad -> conectado, por 10 minutos.
    eric.registrarActividad();
    assertTrue(usuarioEric.estaConectado());
    assertTrue(usuarioEric.tieneUbicacion());
  }

  @Test
  @DisplayName("Req 10: Como sistema, deseo registrar actividad y actualizar la ubicación cada vez que la persona realiza una acción en la app.")
  void requerimiento10() {
    // Recién creado, sin actividad registrada -> inactivo
    System.err.println("ultima actividad: " + usuarioEric.getUltimaFechaActividad() + " ultima ubicación fue a las: " + usuarioEric.getUltimaFechaUbicacion());
    assertFalse(usuarioEric.estaConectado());
    assertFalse(usuarioEric.tieneUbicacion());

    // Acción 1: actualizar foto
    eric.setFoto("C/usuarios/perfiles/foto_buena.jpg");
    // Acción 2: agregar un Tipo
    eric.agregarTipo(new Tipo("Menores de 30", List.of(new FiltroPorRangoEdad(null, 29))));
    // Acción 3: consultar la grilla
    new Grilla(eric, repoPerfiles).obtenerSugerencias(null, null, 100);

    assertTrue(usuarioEric.estaConectado());
    assertTrue(usuarioEric.tieneUbicacion());
    verify(localizador, times(3)).localizar(usuarioEric);
    System.err.println("ultima actividad: " + usuarioEric.getUltimaFechaActividad() + " ultima ubicación fue a las: " + usuarioEric.getUltimaFechaUbicacion());
  }

  @Test
  @DisplayName("Req 11: Como sistema, deseo actualizar periódicamente las ubicaciones desactualizadas sin marcar al usuario como conectado.")
  void requerimiento11() {
    System.out.println("ultima actividad: " + usuarioEric.getUltimaFechaActividad() + " ultima ubicación fue a las: " + usuarioEric.getUltimaFechaUbicacion());
    PerfilRepository repoMockPerfiles = mock(PerfilRepository.class);
    when(repoMockPerfiles.buscarUsuariosConUbicacionDesactualizada()).thenReturn(List.of(usuarioEric));

    // Recién creado, sin actividad registrada -> inactivo
    assertFalse(usuarioEric.estaConectado());
    assertFalse(usuarioEric.tieneUbicacion());

    List<Usuario> desactualizados = repoMockPerfiles.buscarUsuariosConUbicacionDesactualizada();

    // Simula la ejecución del cron ActualizadorUbicaciones que corre periodicamente
    desactualizados.forEach(Usuario::actualizarUbicacion);

    assertFalse(usuarioEric.estaConectado());
    assertTrue(usuarioEric.tieneUbicacion());
    System.out.println("ultima actividad: " + usuarioEric.getUltimaFechaActividad() + " ultima ubicación fue a las: " + usuarioEric.getUltimaFechaUbicacion());
  }

  @Test
  @DisplayName("Req 12: Como persona usuaria, deseo poder configurar alertas para un Tipo indicando un alcance menor a 3 km.")
  void requerimiento12() {
    Alerta alerta = new Alerta(eric, mujeresMayoresEdad, 1.5, notificador);
    repoAlertas.guardar(alerta);

    assertEquals(1.5, alerta.getAlcanceKm());
  }

  @Test
  @DisplayName("Req 13: Como persona usuaria, deseo recibir una notificación cuando se conecte un perfil de mi Tipo dentro del alcance de mi alerta.")
  void requerimiento13() {
    usuarioEric.actualizarUbicacion(); //Le damos una ubicacion
    Alerta alertaEric = new Alerta(eric, mujeresMayoresEdad, 1.5, notificador);
    repoAlertas.guardar(alertaEric);

    // 1. Elizabet (mujer, 36 años) se conecta a 500 mts de eric -> Si notifica
    elizabet.registrarActividad();
    verify(notificador).enviarNotificacion(usuarioEric, "Se conectó " + elizabet.getNombre() + " cerca tuyo, motivo de la alerta: " + mujeresMayoresEdad.getNombre());

    // 2. Yenifer (mujer, 16 años) No cumple con el tipo, y ademas se conectó a 2km (> 1.5km) -> NO notifica
    yenifer.registrarActividad();
    verify(notificador, never()).enviarNotificacion(eq(usuarioEric), contains("Yenifer"));

    // 3. Brian (mujer trans, 18 años) se conecta a 1km -> SÍ notifica
    brian.registrarActividad();
    verify(notificador).enviarNotificacion(usuarioEric, "Se conectó " + brian.getNombre() + " cerca tuyo, motivo de la alerta: " + mujeresMayoresEdad.getNombre());

    // 4. Elizabet ya estaba conectado y vuelve a tener actividad -> NO repite la notificación
    elizabet.registrarActividad();
    verify(notificador, times(1)).enviarNotificacion(usuarioEric, "Se conectó " + elizabet.getNombre() + " cerca tuyo, motivo de la alerta: " + mujeresMayoresEdad.getNombre());
  }

}
