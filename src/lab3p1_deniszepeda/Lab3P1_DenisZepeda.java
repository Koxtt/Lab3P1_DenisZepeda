/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab3p1_deniszepeda;

import java.util.Scanner;

/**
 *
 * @author MARY
 */
public class Lab3P1_DenisZepeda {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner entry = new Scanner (System.in);
        int opc=0;
        System.out.println("----- MENU ------");
        System.out.println("1. Permutaciones");
        System.out.println("2. Valores comunes en Mutliplicacion");
        System.out.println("3. Triangulos Huecos");
        System.out.println("4. Salir");
        opc = entry.nextInt();
        while (opc!=0) {            
            if (opc==1) {
                
                int n = 0;
                int r = 0;
                double fact = 1;
                double fact2 = 1;
                
                System.out.println("Permutaciones");
                boolean vpermitidos = false;
                while (vpermitidos==false) {                    
                    System.out.println("Ingrese el valor de n");
                    n = entry.nextInt();
                    System.out.println("Ingrese el valor de r");
                    r = entry.nextInt();
                    
                    if (n<r) {
                        
                    }
                    if (n>=r&&n>0&&r>0) {
                        vpermitidos=true;
                    }else{
                        System.out.println("Error n no puede ser menor que R, ingrese un numero que sea mayor a R");
                    }
                    System.out.println("Continuando"); 
                    // factorial     
                    while (n>r) {                        
                        fact *= n; // factorial     
                        n--; // factorial
                        System.out.println(fact);
                        fact2 *= r;
                        r--;
                        //System.out.println(fact2);                        
                    }

                }
                
                /* // factorial     
                 // factorial         
*/
                
            }else{
                if (opc==2) {
                    System.out.println("Valores comunes en Multiplicacion");
                    
                }else{
                    
                }if (opc==3) {
                    System.out.println("Triangulo Huecos");
                    System.out.println("Ingrese el tamano deseado para el triangulo vacio");
                    int trianvacio = entry.nextInt();

                    int filas = 1; 
                    while (filas <= trianvacio) {

                        int contesp = filas;
                        while (contesp < trianvacio) {
                            System.out.print(" ");
                            contesp++;
                        }

                        int col = 1; 
                        while (col <= (2 * filas - 1)) {
                            if (col == 1 || col == (2 * filas - 1) || filas == trianvacio) {
                                System.out.print("*");
                            } else {
                                System.out.print(" ");
                            }
                            col++;
                        }

                       
                        System.out.println(); 
                        filas++;
                    }
                }else{
                
                    }
                }
             }   
        }
    }
