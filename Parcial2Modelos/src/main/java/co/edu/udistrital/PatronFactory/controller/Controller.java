/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udistrital.PatronFactory.controller;

import co.edu.udistrital.PatronDecorator.concretos.EncabezadoDecorador;
import co.edu.udistrital.PatronDecorator.concretos.MarcaAguaDecorador;
import co.edu.udistrital.PatronDecorator.concretos.PieConFechaDecorador;
import co.edu.udistrital.PatronFactory.model.Reporte;
import co.edu.udistrital.PatronFactory.model.ReporteFactory;
import co.edu.udistrital.PatronFactory.view.View;
import co.edu.udistrital.PatronSingleton.Configuracion;

/**
 *
 * @author Win10
 */
public class Controller {

    private View vista;
    private Reporte reporteBasic;
    private ReporteFactory fabrica;

    public Controller() {
        vista = new View();
        fabrica = new ReporteFactory();
    }

    public void run() {
        Configuracion config = Configuracion.getInstance();
        config.setDirectorioSalida("C:/Documentos/Finales/"); 
        config.setMostrarMarcaAgua(true); 

        vista.mostrarInformacion("Llene los siguientes datos por favor:\n-Titulo\n-Fecha\nContenido documento");
        String tituloF = vista.obtenerOpcion("Ingrese el titulo");
        String FechaF = vista.obtenerOpcion("Ingrese la fecha");
        String contenido = vista.obtenerOpcion("Ingrese el contenido");

        String tipoReporte = vista.obtenerOpcion("Escriba el formato deseado (PDF, HTML, Excel)");

        reporteBasic = fabrica.crearReporte(tipoReporte);

        if (reporteBasic != null) {
            reporteBasic.setTitulo(tituloF);
            reporteBasic.setFecha(FechaF);
            reporteBasic.setInformacion(contenido);

            String opcEncabezado = vista.obtenerOpcion("¿Desea agregar Encabezado Personalizado? (si/no)");
            if (opcEncabezado.equalsIgnoreCase("si")) {
                reporteBasic = new EncabezadoDecorador(reporteBasic, "Empresa X - Confidencial");
            }

            String opcMarca = vista.obtenerOpcion("¿Desea agregar Marca de Agua? (si/no)");
            if (opcMarca.equalsIgnoreCase("si")) {
                reporteBasic = new MarcaAguaDecorador(reporteBasic);
            }

            String opcPie = vista.obtenerOpcion("¿Desea agregar Pie de Pagina con fecha? (si/no)");
            if (opcPie.equalsIgnoreCase("si")) {
                reporteBasic = new PieConFechaDecorador(reporteBasic);
            }

            reporteBasic.generarContenido();
        } else {
            vista.mostrarInformacion("Informacion invalida, vuelva a intentarlo");
        }
    }
}
