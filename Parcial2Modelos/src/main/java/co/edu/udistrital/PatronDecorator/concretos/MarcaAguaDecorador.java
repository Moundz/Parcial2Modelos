/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udistrital.PatronDecorator.concretos;

import co.edu.udistrital.PatronDecorator.model.ReporteDecorador;
import co.edu.udistrital.PatronFactory.model.Reporte;
import co.edu.udistrital.PatronSingleton.Configuracion;

/**
 *
 * @author Win10
 */


public class MarcaAguaDecorador extends ReporteDecorador {

    public MarcaAguaDecorador(Reporte reporte) {
        super(reporte);
    }

    @Override
    public void generarContenido() {
        // ACCESO AL SINGLETON: Verificamos si la marca de agua está activa globalmente
        boolean activa = Configuracion.getInstance().isMostrarMarcaAgua();

        if (activa) {
            System.out.println(">>> MARCA DE AGUA: COPIA NO CONTROLADA <<<");
        }

        super.generarContenido();

        if (activa) {
            System.out.println(">>> FIN MARCA DE AGUA <<<");
        }
    }
}
