/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udistrital.PatronFactory.view;


import java.util.Scanner;
/**
 *
 * @author Win10
 */


public class View {

    private Scanner sc = new Scanner(System.in);

    public void mostrarInformacion(String mensaje) {
        System.out.println(mensaje);
    }

    public String obtenerOpcion(String mensaje) {
        System.out.println(mensaje);
        String m = sc.nextLine();
        return m;
    }
    
    public int obtenerValor(String mensaje){
        System.out.println(mensaje);
        int n = sc.nextInt();
        return n;
    }
}