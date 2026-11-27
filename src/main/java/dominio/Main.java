package dominio;

import persistencia.DatosIniciales;

public class Main {

  public static void main(String[] args) {
    //Para cambiar la forma de persistir y usar una base de datos descomentar la opción 1 y comentar la opción 2
    DatosIniciales.init();
  }
}
