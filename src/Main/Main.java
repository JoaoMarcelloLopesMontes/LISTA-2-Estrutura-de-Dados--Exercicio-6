/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

import Metodo.Metodo;
import javax.swing.*;

public class Main {
    public static void main (String args[]){
    Metodo m = new Metodo();
    int i,tamanho;
    
    do{
        tamanho = Integer.parseInt(JOptionPane.showInputDialog("Digite um tamanho para seu vetor > 1 "));
    }while(tamanho <= 1);
    int[] vet = new int[tamanho];
    
    for(i =0;i < vet.length; i++){
    vet[i] = Integer.parseInt(JOptionPane.showInputDialog("Digte um valor para [" + i+"]" ));
    
    }
    
   System.out.print("Vetor sem estar trocado: \n");

    for(i =0;i < vet.length; i++){
    System.out.print("["+vet[i]+"],");
    
    }
    
    vet = m.VetorReverso(vet,vet.length - 1,0);
    
    System.out.print("\nVetor depois de estar trocado: \n");

     for(i =0;i < vet.length ; i++){
    System.out.print("["+vet[i]+"],");
    
    }
     
    }
}
