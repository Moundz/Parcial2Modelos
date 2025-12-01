/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udistrital.PatronDecorator.model;

import co.edu.udistrital.PatronFactory.model.Reporte;

/**
 *
 * @author Win10
 */
public abstract class ReporteDecorador extends Reporte {
    
    // Referencia al reporte que estamos decorando (puede ser un PDF, un Excel u otro decorador)
    protected Reporte reporteDecorado;

    public ReporteDecorador(Reporte reporte) {
        this.reporteDecorado = reporte;
    }

    @Override
    public void generarContenido() {
        // Delegamos la tarea al reporte que tenemos guardado
        this.reporteDecorado.generarContenido();
    }
}
