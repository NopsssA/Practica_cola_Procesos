package Colas;

//ingreso de librerias necesarias 
import java.util.Scanner;

public class Main {
    //se crea el objeto que llamara la clase de procesos
    private static Procesos prc = new Procesos();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        //se crea la variable de las opciones para desarrollarla en el menu y en el ciclo para que se repita hasta que el usuario quiera salir de este mismo
        int opc;
        
        //crea el ciclo do while
        do {
            System.out.println("\n--- Menú Principal ---");
            System.out.println("1. Crear proceso\n"
                    + "2. Mostrar cola\n"
                    + "3. Ejecutar procesos\n"
                    + "4. Salir");
            System.out.print("Selecciona una opción: ");
            opc = sc.nextInt();
            
            //dependiendo de lo que selecciono el usuario, se hara lo siguiente
            switch (opc) {
                case 1:
                    prc.crearProceso();
                    break;
                case 2:
                    prc.mostrarCola();
                    break;
                case 3:
                    prc.Ejecutar_procesos();
                    break;
                case 4:
                    System.out.println("Hasta Luego");
                    break;
                default:
                    System.out.println("No existe esa opcion, por favor, seleccione alguno existente");
            }
            //si el usuario da 4 se detendra el programa
        } while (opc != 4);
    }
}