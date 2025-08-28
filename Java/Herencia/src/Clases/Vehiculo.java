/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author Carlos
 */
public class Vehiculo {
         String Fecha_fabricacion;
         String Vin_chasis;
         String Vin_motor;
        
        public Vehiculo (String Fecha_fabricacion, String Vin_chasis, String Vin_motor){
            
            this.Fecha_fabricacion = Fecha_fabricacion;
            
            System.out.println("La fecha de fabricacion es: " + Fecha_fabricacion);
            
            this.Vin_chasis = Vin_chasis;
            
            System.out.println("El numero del chasis es: " + Vin_chasis);
            
            this.Vin_motor = Vin_motor;
            
            System.out.println("El numero del motor es: " + Vin_motor);             
        }        
        
        public String Imprimir (){
            
            return this.Fecha_fabricacion + this.Vin_chasis + this.Vin_motor;
        }
    
}
