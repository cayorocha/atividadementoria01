import java.util.*;
import java.lang.*;
import java.io.*;


class Main {
    public static void main(String[] args) {

        
    double nota1b1 = 8;
    double nota2b1 = 6;
        
    double nota1b2 = 4;
    double nota2b2 = 8;

    double nota1b3 = 9;
    double nota2b3 = 8;
        
    double nota1b4 = 4;
    double nota2b4 = 8;

    double mediab1 = (nota1b1 + nota2b1)/2;
    double mediab2 = (nota1b2 + nota2b2)/2;

    double medias1 = (mediab1 + mediab2)/2;

    double mediab3 = (nota1b3 + nota2b3)/2;
    double mediab4 = (nota1b2 + nota2b4)/2; 

    double medias2 = (mediab3 + mediab4)/2;
        
    double media_final = (mediab1 + mediab2 +mediab3 + mediab4)/4;


   System.out.println("1º Bimestre: " + mediab1);
   System.out.println("2º Bimestre: " + mediab2);

   System.out.println("1º Semestre: " + medias1);
   System.out.println("-------------------");
    
   System.out.println ("3º Bimestre: " + mediab3);
   System.out.println("4º Bimestre: " + mediab4);
    
   System.out.println("1º Semestre: " + medias2);
   System.out.println("-------------------");
    
        System.out.println("media final:" + media_final);


    }
}