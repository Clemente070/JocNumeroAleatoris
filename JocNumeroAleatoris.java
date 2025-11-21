/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.jocnumeroaleatoris;
import java.util.Scanner;
/**
 *
 * @author aclemente
 */
public class JocNumeroAleatoris {

    public static void main(String[] args) {

        Scanner llegir = new Scanner(System.in);

        int random = (int) (Math.random() * 11);
        int numero;
            do{
                try{
                    System.out.println("Adivina el numero aleatori: ");
                    numero = llegir.nextInt();
                    if (numero<0){
                        throw new ArithmeticException("L'usuari ha de tindre 3 o mes carcaters");                
                    }

                    if (numero != random){
                        System.out.println("No has endevinat el numero");
                    }
                    
                }catch (ArithmeticException e){
                    System.out.println("Molt malament, no pot ser un numero negatiu");
                    break;
                }
            }while (numero != random);
                System.out.println("Has guanyat el numero random era: " + random + ". Felicitats!");
      

    }
}     
