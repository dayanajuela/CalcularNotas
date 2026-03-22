/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calcularnotas;
import java.util.Scanner; 
/**
 *
 * @author Dayana Juela
 */
public class CalcularNotas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        // Pedir las notas al usuario
        System.out.println("--- Cálculo de Promedio ---");
        System.out.print("Ingresa la primera nota: ");
        double n1 = sc.nextDouble();
        
        System.out.print("Ingresa la segunda nota: ");
        double n2 = sc.nextDouble();
        
        System.out.print("Ingresa la tercera nota: ");
        double n3 = sc.nextDouble();

        // Llamada a la función y almacenamiento del resultado
        double resultado = calcularPromedio(n1, n2, n3);

        // Mostrar el resultado en pantalla
        System.out.println("El promedio final es: " + resultado);
    }

    // Definición de la función
    public static double calcularPromedio(double nota1, double nota2, double nota3) {
        // Cálculo del promedio
        double promedio = (nota1 + nota2 + nota3) / 3;
        
        // Uso de return para devolver el valor
        return promedio;
    }
}
