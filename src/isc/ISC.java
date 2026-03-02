/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package isc;
import java.util.Scanner;

/**
 *
 * @author user
 */
public class ISC {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {   
        // TODO code application logic here
        System.out.print("Informe o numero de respostas Boas: ");
        Scanner entrada = new Scanner (System.in);
        int FB = entrada.nextInt();
        
        System.out.print("Informe o numero de respostas Regulares: ");
        int FRE = entrada.nextInt();
        
        System.out.print("Informe o numero de respostas Ruins: ");
        int FRU = entrada.nextInt();
        
        entrada.close();
                
                int soma = (10*FB + 5*FRE + 1*FRU);  
                
        int Resultado = FB + FRE + FRU;
        double ISC = soma * 1.0/Resultado;
        
        System.out.printf("O indice de satisfacao do cliente e: %.2f%%\n",ISC);
        
        if(ISC>=8){
            System.out.println("Parabens, o indice de satisfacao e otimo!");
        }
        
        else if(ISC>=5){
            System.out.println("O indice de satisfacao do cliente e regular.");
        }      
        
        else{
            System.out.println("Sinto muito, o indice de satisfacao do cliente e Ruim.");
        }
    }
    
}
