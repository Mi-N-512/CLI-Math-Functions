/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mathfunctions;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Mathfunctions {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int a = -21;
        System.out.println(Math.abs(a));
        
        double b = 7.233753567644554;
        double c = Math.ceil(b);
        System.out.println(Math.round(c)*100/100);
        System.out.println(Math.ceil(b));
        System.out.println(Math.floor(b));
       double pow1 = Math.pow(2, 8);
        System.out.println(pow1);
        double sqrt9 = Math.sqrt(9);
        System.out.println(sqrt9);
        
        
        
    }
    
}
