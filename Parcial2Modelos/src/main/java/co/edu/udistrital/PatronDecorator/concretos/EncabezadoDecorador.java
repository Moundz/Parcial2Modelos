/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udistrital.PatronDecorator.concretos;

import co.edu.udistrital.PatronDecorator.model.ReporteDecorador;
import co.edu.udistrital.PatronFactory.model.Reporte;

/**
 *
 * @author Win10
 */
public class EncabezadoDecorador extends ReporteDecorador {
    
    private String textoEncabezado;

    public EncabezadoDecorador(Reporte reporte, String textoEncabezado) {
        super(reporte);
        this.textoEncabezado = textoEncabezado;
    }

    @Override
    public void generarContenido() {
        System.out.println("**************************************");
        System.out.println("ENCABEZADO PERSONALIZADO: " + this.textoEncabezado);
        System.out.println("**************************************");
        
        super.generarContenido();
    }
}