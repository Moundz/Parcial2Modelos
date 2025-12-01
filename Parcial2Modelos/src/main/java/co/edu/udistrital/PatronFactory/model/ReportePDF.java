/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udistrital.PatronFactory.model;

/**
 *
 * @author Win10
 */
public class ReportePDF extends Reporte {
 
    public ReportePDF() {
    }

    @Override
    public void generarContenido() {
        System.out.println("-- GENERANDO PDF --");
        System.out.println("Agregando metadatos PDF...");
        

        System.out.println("TITULO:  " + this.titulo);
        System.out.println("FECHA:   " + this.fecha);
        System.out.println("CUERPO:   " + this.informacion);
        
        System.out.println("---- PDF GENERADO EXITOSAMENTE ----\n");
    }
}
