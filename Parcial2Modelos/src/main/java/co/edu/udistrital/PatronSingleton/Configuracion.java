/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udistrital.PatronSingleton;

/**
 *
 * @author Win10
 */
public class Configuracion {

    // 1. Variable estática privada para guardar la única instancia
    private static Configuracion instancia;

    // Atributos de configuración
    private String directorioSalida;
    private String formatoPorDefecto;
    private boolean mostrarMarcaAgua;

    // 2. Constructor PRIVADO para que nadie pueda hacer 'new ConfiguracionSistema()'
    private Configuracion() {
        // Valores por defecto iniciales
        this.directorioSalida = "C:/MisReportes/";
        this.formatoPorDefecto = "PDF";
        this.mostrarMarcaAgua = true; 
    }

    // 3. Método público estático para obtener la única instancia
    public static Configuracion getInstance() {
        if (instancia == null) {
            instancia = new Configuracion();
        }
        return instancia;
    }

    // Getters y Setters
    public String getDirectorioSalida() {
        return directorioSalida;
    }

    public void setDirectorioSalida(String directorioSalida) {
        this.directorioSalida = directorioSalida;
    }

    public String getFormatoPorDefecto() {
        return formatoPorDefecto;
    }

    public void setFormatoPorDefecto(String formatoPorDefecto) {
        this.formatoPorDefecto = formatoPorDefecto;
    }

    public boolean isMostrarMarcaAgua() {
        return mostrarMarcaAgua;
    }

    public void setMostrarMarcaAgua(boolean mostrarMarcaAgua) {
        this.mostrarMarcaAgua = mostrarMarcaAgua;
    }
}
