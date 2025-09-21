/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tostring;

/**
 *
 * @author rivar
 */
public class Principal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Persona per1 = new Persona("Fulano", "pepe", 33, false);
        Persona per2 = new Persona("ñeri", "coco", 23, false);
        Persona per3 = new Persona("sari", "caco", 13, true);
        System.out.println(per1);
        System.out.println(per2);
        System.out.println(per3);
        
        
        
    }
    
}
