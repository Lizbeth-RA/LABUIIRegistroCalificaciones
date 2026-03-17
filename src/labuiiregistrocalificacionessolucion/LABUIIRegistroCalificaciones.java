package labuiiregistrocalificacionessolucion;

import java.util.InputMismatchException;
import java.util.Scanner;


/**
 * 
 * @author alopezorozco
 * Modificado por: Lizbeth Rodríguez Avelar
 */
public class LABUIIRegistroCalificaciones 
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {

        // TODO 15: Crea un objeto de tipo Scanner para capturar los datos
        // el objeto se debe de llamar teclado
        Scanner teclado = new Scanner(System.in);

        try 
        {
            // TODO 16: Pide que se escriba
            // el nombre del Alumno
            System.out.print("Escribe el nombre del alumno: ");

            // TODO 17: Captura el nombre del alumno en una variable
            // de tipo String llamada nombre, utiliza el método nextLine() del objeto scanner
            String nombre = teclado.nextLine();

            // TODO 18: Crea un objeto de tipo Alumno y pasa en su inicialización
            // la variable nombre     
            Alumno alumno = new Alumno(nombre);

            // TODO 19: Implementa un for donde pidas las cinco 
            // calificaciones para el alumno
            for (int i = 0; i < 5; i++) 
            {
                // TODO 20: Solicita cada calificación:
                // Ejm. "Escribe la calificacion No. " + (i + 1) +": ""
                System.out.print("Escribe la calificacion No. " + (i + 1) + ": ");

                // TODO 21: Crea una variable de tipo double y lee la calificacion
                // que de de alta el usuario, utiliza el método nextDouble
                double calificacion = teclado.nextDouble();

                // TODO 22: Llama al método setCalificacion del objeto alumno y
                // pásale los parámetros indicados
                alumno.setCalificaciones(i, calificacion);

            }

            // TODO 23: Obten ahora el promedio del alumno
            // no necesitas crear un objeto de tipo CalculadoraPromedio
            // solo escribe el nombre de la clase y llama al método
            // calcularPromedio, crea una variable llamada promedioFinal de tipo double
            // para que asignes el valor obtenido
            double promedioFinal = CalculadoraPromedio.calcularPromedio(alumno);

            // TODO 24: Ahora imprime el nombre del alumno llamando al método getNombre()
            System.out.println("\nAlumno: " + alumno.getNombre());

            // TODO 25: Imprime enseguida su promedio final
            System.out.println("Promedio Final: " + promedioFinal);
        } 
        catch (InputMismatchException e) // Atrapa cuando el usuario escribe algo que no es número
            // en double calificacion = teclado.nextDouble();
        {
            System.out.println("Error: Escribe una calificacion valida entre 0 y 10.");
        } 
        catch (RuntimeException e) // Atrapa errores lanzados por mi misma en mis otras clases
        {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
