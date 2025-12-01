/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udistrital.PatronDecorator.concretos;

import co.edu.udistrital.PatronDecorator.model.ReporteDecorador;
import co.edu.udistrital.PatronFactory.model.Reporte;
import java.time.LocalDate;

/**
 *
 * @author Win10
 */
public class PieConFechaDecorador extends ReporteDecorador {

    public PieConFechaDecorador(Reporte reporte) {
        super(reporte);
    }

    @Override
    public void generarContenido() {
        super.generarContenido();
        
        
        System.out.println("--------------------------------------");
        System.out.println("Pie de página generado el: " + LocalDate.now());
        System.out.println("Derechos Reservados 2025");
        System.out.println("--------------------------------------\n");
    }
}
