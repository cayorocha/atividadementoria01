import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) { 
        Scanner scanner = new Scanner(System.in);
         double celsius = scanner.nextDouble();

        double Fahrenheit = (celsius * 9/5) + 32;
        double Kelvin = celsius + 273.15;
        
        System.out.println("Temperatura em celsius: " + celsius );
        System.out.println("Temperatura em :Fahrenheit" + Fahrenheit );
        System.out.println("Temperatura em  Kelvin" + Kelvin );
        
        
    }   
     
}







        