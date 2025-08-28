/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;
 import Clases.Vehiculo;
/**
 *
 * @author Carlos
 */
public class Automovil extends Vehiculo {
    
    String marca;
    String modelo;
    float precio;
    
    public Automovil(String Fecha_fabricacion, String Vin_chasis, String Vin_motor, String marca, String modelo, float precio) {
        super(Fecha_fabricacion, Vin_chasis, Vin_motor);
        
        this.marca = marca;
        System.out.println("La marca del auto es: " + marca);
        
        this.modelo = modelo;
        System.out.println("El modelo del auto es: " + modelo);
        
        this.precio = precio;
        System.out.println("El precio del auto es: " + precio);
        
    }
    
    
}
