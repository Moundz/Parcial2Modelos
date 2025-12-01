/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udistrital.PatronFactory.model;

/**
 *
 * @author Win10
 */
public class ReporteExcel extends Reporte {

    public ReporteExcel(){
    }

    @Override
    public void generarContenido() {
        System.out.println("-- GENERANDO EXCEL  --");
        System.out.println("Configurando hoja de cálculo...");

        System.out.println("[A2] TITULO:     " + this.titulo);
        System.out.println("[A3] FECHA:      " + this.fecha);
        System.out.println("[B5] DETALLE:    " + this.informacion);
        
        System.out.println("Aplicando fórmulas...");
        System.out.println("---- EXCEL GENERADO EXITOSAMENTE ----\n");
    }
}