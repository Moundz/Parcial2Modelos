/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udistrital.PatronFactory.model;

/**
 *
 * @author Win10
 */
public abstract class Reporte {
    
    protected String titulo;
    protected String fecha;
    protected String informacion;

    public Reporte(){
    }
    
    

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public void setInformacion(String informacion) {
        this.informacion = informacion;
    }
    
    
    
    public abstract void generarContenido();
}
