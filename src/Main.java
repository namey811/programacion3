
import Clases.Persona;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Ing. Narvaez Mejia
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        // Llamado al constructor sin argumentos
        Persona p = new Persona();
        
        p.setCedula(123456789);
        System.out.println("El valor asignado actualmente a la cedula es: " +p.getCedula());
        //Llamado al constructor con argumentos
        
        Persona p2 = new Persona(1234,"Ivan");
    }
    
}
