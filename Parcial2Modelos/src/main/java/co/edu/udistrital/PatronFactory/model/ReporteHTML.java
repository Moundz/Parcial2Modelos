/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udistrital.PatronFactory.model;

/**
 *
 * @author Win10
 */
public class ReporteHTML extends Reporte {

    public ReporteHTML(){
    }

    @Override
    public void generarContenido() {
        System.out.println("-- GENERANDO HTML --");
        System.out.println("<html>");
        System.out.println("  <body>");
        System.out.println("    <h1>" + this.titulo + "</h1>");
        System.out.println("    <small>" + this.fecha + "</small>");
        System.out.println("    <p>" + this.informacion + "</p>");
        System.out.println("  </body>");
        System.out.println("</html>");
        System.out.println("---- HTML GENERADO EXITOSAMENTE ----\n");
    }
}
