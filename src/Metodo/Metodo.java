/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Metodo;


public class Metodo {
    public Metodo(){
    super();
    
    }
    
    public int[] VetorReverso(int[] vet,int tamanho,int contador){
        
      if (contador >= tamanho - contador) {
        return vet;
    }  
    int guarda = vet[tamanho - contador];
    vet[tamanho - contador] = vet[contador];
    vet[contador] = guarda;
    
    return VetorReverso(vet,tamanho,contador + 1);
    
    
    }
}
