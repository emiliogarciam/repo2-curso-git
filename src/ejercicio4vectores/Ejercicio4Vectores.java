
package ejercicio4vectores;

import java.util.Scanner;

public class Ejercicio4Vectores {

    public static void main(String[] args) {
        
        double sueldos[]=new double[12];
        Scanner teclado = new Scanner(System.in);
        
        for(int i = 0; i < sueldos.length; i++){
            System.out.println("Ingresa el sueldo del mes en el indice: " + (i+1) );
            sueldos[i] = teclado.nextDouble();
        }
        
        double suma = 0;
        for(int i = 0; i < sueldos.length; i++){
            suma = suma + sueldos[i];
        }
        
        double promedio;
        promedio = suma/sueldos.length;
        System.out.println("La suma total de los sueldos del año es de: " +suma);
        System.out.println("El promedio de los sueldos del año es de: " +promedio);
          
    }
    
}
