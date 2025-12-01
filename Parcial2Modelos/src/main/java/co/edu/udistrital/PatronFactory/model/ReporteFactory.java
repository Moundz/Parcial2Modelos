/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udistrital.PatronFactory.model;

import co.edu.udistrital.PatronSingleton.Configuracion;

/**
 *
 * @author Win10
 */


public class ReporteFactory {

    public Reporte crearReporte(String tipo) {
        
        // ACCESO AL SINGLETON: Obtenemos el directorio de salida global
        String ruta = Configuracion.getInstance().getDirectorioSalida();
        
        // Si el usuario no escribe nada, usamos el formato por defecto del Singleton
        if (tipo == null || tipo.trim().isEmpty()) {
            tipo = Configuracion.getInstance().getFormatoPorDefecto();
            System.out.println("No se especificó tipo. Usando por defecto: " + tipo);
        }

        System.out.println("Preparando guardado en: " + ruta);

        switch (tipo.trim().toUpperCase()) {
            case "PDF":
                return new ReportePDF();
            case "EXCEL":
                return new ReporteExcel();
            case "HTML":
                return new ReporteHTML();
            default:
                return null;
        }
    }
}


