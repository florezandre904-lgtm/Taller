/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication3;

import java.lang.invoke.MethodHandles;
import javax.swing.JOptionPane;

/**
 *
 * @author Andrea Florez
 */
public class JavaApplication3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       ejercicio5() ;
    }
    public static void ejercicio1 () {
        int n1 = Integer.parseInt(JOptionPane.showInputDialog("ingrese un numero entero "));
        if ((n1%3==0)&&(100>n1 && 200<n1)) {
            JOptionPane.showMessageDialog(null, "el numero " + n1 + " si es multiplo de tres y esta en dentro del rango (110-200");
        }
        else {
            JOptionPane.showMessageDialog(null, "el numero " + n1 + " no es multiplo de tres y no esta en dentro del rango (110-200");
            
        }
    }
    public static void ejercicio2 () {
        int mes = Integer.parseInt(JOptionPane.showInputDialog(" ingrese su mes de nacimiento "));
        int dia = Integer.parseInt(JOptionPane.showInputDialog(" ingrese el dia en que nacio "));
        switch (mes) {
            case 1:
                if ((mes == 01 )&& (dia<20)) {
                    JOptionPane.showMessageDialog(null," su signo zodiacal es capricornio");
                }
                else {
                    JOptionPane.showMessageDialog(null," su signo zodiacal es acuario ");
                }
                break;
            case 2:
                if ((mes == 02 )&& (dia<19)) {
                    JOptionPane.showMessageDialog(null," su signo zodiacal es acuario");
                }
                else {
                    JOptionPane.showMessageDialog(null," su signo zodiacal es piscis ");
                }
                break;
            case 3:
                if ((mes == 03 )&& (dia<21)) {
                    JOptionPane.showMessageDialog(null," su signo zodiacal es piscis");
                }
                else {
                    JOptionPane.showMessageDialog(null," su signo zodiacal es aries ");
                }
                break;
            case 4:
                if ((mes == 04 )&& (dia<20)) {
                    JOptionPane.showMessageDialog(null," su signo zodiacal es aries");
                }
                else {
                    JOptionPane.showMessageDialog(null," su signo zodiacal es tauro ");
                }
                break;
            case 5:
                if ((mes == 05 )&& (dia<21)) {
                    JOptionPane.showMessageDialog(null," su signo zodiacal es tauro");
                }
                else {
                    JOptionPane.showMessageDialog(null," su signo zodiacal es gèminis ");
                }
                break;
            case 6:
                if ((mes == 06 )&& (dia<21)) {
                    JOptionPane.showMessageDialog(null," su signo zodiacal es gèminis");
                }
                else {
                    JOptionPane.showMessageDialog(null," su signo zodiacal es càncer ");
                }
                break;
            case 7:
                if ((mes == 07 )&& (dia<23)) {
                    JOptionPane.showMessageDialog(null," su signo zodiacal es càncer");
                }
                else {
                    JOptionPane.showMessageDialog(null," su signo zodiacal es leo ");
                }
                break;
            case 8:
                if ((mes == 8 )&& (dia<23)) {
                    JOptionPane.showMessageDialog(null," su signo zodiacal es leo");
                }
                else {
                    JOptionPane.showMessageDialog(null," su signo zodiacal es virgo ");
                }
                break;
            case 9:
                if ((mes == 9 )&& (dia<23)) {
                    JOptionPane.showMessageDialog(null," su signo zodiacal es virgo");
                }
                else {
                    JOptionPane.showMessageDialog(null," su signo zodiacal es libra ");
                }
                break;
            case 10:
                if ((mes == 10 )&& (dia<23)) {
                    JOptionPane.showMessageDialog(null," su signo zodiacal es libra");
                }
                else {
                    JOptionPane.showMessageDialog(null," su signo zodiacal es escorpio ");
                }
                break;
            case 11:
                if ((mes == 11 )&& (dia<22)) {
                    JOptionPane.showMessageDialog(null," su signo zodiacal es escorpio");
                }
                else {
                    JOptionPane.showMessageDialog(null," su signo zodiacal es sagitario ");
                }
                break;
            case 12:
                if ((mes == 12 )&& (dia<22)) {
                    JOptionPane.showMessageDialog(null," su signo zodiacal es sagitario");
                }
                else {
                    JOptionPane.showMessageDialog(null," su signo zodiacal es capricornio ");
                }
                break;
        }
    }
    public static void ejercicio3 () {
        Float vp = Float.parseFloat(JOptionPane.showInputDialog("ingrese el valor del producto"));
        Float des= Float.parseFloat(JOptionPane.showInputDialog("ingrese el valor del descuento"));
        Float p = (vp-des);
        JOptionPane.showMessageDialog(null,"el valor a pagar es de "+ p);   
    }
    public static void ejercicio4 () {
        int x1 = Integer.parseInt(JOptionPane.showInputDialog("ingrese un numero "));
        int x2 = Integer.parseInt(JOptionPane.showInputDialog("ingrese un numero "));
        int x3 = Integer.parseInt(JOptionPane.showInputDialog("ingrese un numero "));
        if ((x1>x2)&&(x2>x3)){
            JOptionPane.showMessageDialog(null,"el numero mayor es " + x1);
            JOptionPane.showMessageDialog(null, x1+">"+x2+">"+x3);
        } 
        if ((x2>x1)&&(x1>x3)) {
            JOptionPane.showMessageDialog(null,"el numero mayor es " + x2);
            JOptionPane.showMessageDialog(null, x2+">"+x1+">"+x3);
        } 
        if ((x3>x2)&&(x2>x1)) {
            JOptionPane.showMessageDialog(null,"el numero mayor es " + x3);
            JOptionPane.showMessageDialog(null, x3+">"+x2+">"+x1);
        } 
        if ((x1>x3)&&(x3>x2)) {
            JOptionPane.showMessageDialog(null,"el numero mayor es " + x1);
            JOptionPane.showMessageDialog(null, x1+">"+x3+">"+x2);
        } 
        if ((x2>x3)&&(x3>x1)) {
            JOptionPane.showMessageDialog(null,"el numero mayor es " + x2);
            JOptionPane.showMessageDialog(null, x2+">"+x3+">"+x1);
        } 
        if ((x3>x1)&&(x1>x2)) {
            JOptionPane.showMessageDialog(null,"el numero mayor es " + x3);
            JOptionPane.showMessageDialog(null, x3+">"+x1+">"+x2);
        } 
    }
    public static void ejercicio5() {
        int dia = Integer.parseInt(JOptionPane.showInputDialog("ingrese la fecha de un dia "));
        int mess = Integer.parseInt(JOptionPane.showInputDialog("dijite un  mes "));
        int año = Integer.parseInt(JOptionPane.showInputDialog("ingrese el año "));
          switch (mess) {

        case 1:
            
            if (dia < 31) {dia++ ;
            
            } else {dia = 1 ; mess = 2;
            
            } break;

        case 2:
            
            if (dia < 28) { dia++ ;
            
            } else { dia = 1 ; mess = 3 ;
            
            }break;

        case 3:
            
            if (dia < 31) { dia++ ;
            
            } else {dia = 1 ; mess = 4 ;
            
            }break;
            
        case 4:
            
            if (dia < 30) {dia++ ;
            
            } else {dia = 1 ; mess = 5 ;
            
            }break;

        case 5: 
            
            if (dia < 31) { dia++ ;
            
            } else { dia = 1 ; mess = 6 ;
            
            }break;

        case 6: 
            
            if (dia < 30) { dia++ ;
            
            } else {dia = 1 ; mess = 7 ;
            
            }break;

        case 7: 
            
            if (dia < 31) { dia++ ;
            
            } else { dia = 1 ; mess = 8 ;
            
            }break;
    
        case 8: 
            
            if (dia < 31) {dia++ ;
            
            } else {dia = 1 ; mess = 9 ;
            
            }
           break;
        case 9: 
            
            if (dia < 30) { dia++ ;
            
            } else { dia = 1 ; mess = 10 ;
            
            }break;

        case 10: 
            
            if (dia < 31) {dia++ ;
            
            } else { dia = 1 ; mess = 11 ;
            
          }break;
        case 11: 
            
            if (dia < 30) { dia++ ;
            
            } else { dia = 1 ; mess = 12 ;
            
            } break;
            
        case 12: // Diciembre
            if (dia < 31) { dia++ ;
            
            } else { dia = 1 ; mess = 1; año++ ;
            
            }break;
    }

    JOptionPane.showMessageDialog(null, "La fecha siguiente es: " + dia + "/" + mess + "/" + año);
}
        
    }
    

