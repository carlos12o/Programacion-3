/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package herencia;

import Clases.Automovil;

/**
 *
 * @author Carlos
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Automovil A = new Automovil("2022-06-15", "WP0ZZZY1ZNSA12345", "EAM-HPB-220531-00789", "Porsche", "Taycan", 750000000);
        
        System.out.println(A.Imprimir());
    }
    
}
