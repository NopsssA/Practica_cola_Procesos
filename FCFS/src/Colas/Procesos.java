package Colas;

//importacion de librerias necesarias
import java.util.ArrayList;
import java.util.Scanner;

public class Procesos {
    //se almacena en un void lo siguiene
    //se crea el arreglo, asi como otro ingreso de escaner para mantener o almacenar variables
    private ArrayList<SubProceso> colaProcesos = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);
    //por medio del objeto act se llamara a la 3ra clase
    private Actividades act = new Actividades();
    
    //en caso de haber seleccionado la primera opcion se crea otro switch para verificar que es lo que el usuario quiere
    public void crearProceso() {
        System.out.println("\n--- Crear Proceso ---");
        System.out.println("1. Contar letras\n"
                +"2. Mostrar números\n"
                +"3. Mostrar palabra varias veces");
        System.out.print("Selecciona una opción: ");
                
        int opt = sc.nextInt();
        //de a cuerdo a lo que el usuario haya seleccionado
        switch (opt) {
            case 1:
                System.out.print("Ingresa una palabra: ");
                String palabra = sc.nextLine();
                colaProcesos.add(new ContarLetras(palabra));
                System.out.println("Proceso 'Contar Letras' agregado.");
                break;
            case 2:
                System.out.print("Ingresa el número final: ");
                int numeroFinal = sc.nextInt();
                // Limpiar el scanner
                sc.nextLine(); 
                colaProcesos.add(new MostrarNumeros(numeroFinal));
                System.out.println("Proceso 'Mostrar Números' agregado.");
                break;
            case 3:
                System.out.print("Ingresa una palabra: ");
                String palabraRep = sc.nextLine();
                System.out.print("Ingresa el número de veces: ");
                int veces = sc.nextInt();
                // Limpiar el scanner
                sc.nextLine(); 
                colaProcesos.add(new RepetirPalabra(palabraRep, veces));
                System.out.println("Proceso 'Repetir Palabra' agregado.");
                break;
            default:
                System.out.println("No existe esa opcion");
        }
    }
    
    //En caso de que el usuario haya elegido la segunda opcion
    public void mostrarCola() {
        //si en la cola no hay ningun proceso creado se procesara lo siguiente
        if (colaProcesos.isEmpty()) {
            System.out.println("No hay procesos en la cola.");
            //en el caso contrario, se mostrara que es lo que ha hecho y pedido el usuario
        } else {
            System.out.println("\n--- Procesos en Cola ---");
            for (int i = 0; i < colaProcesos.size(); i++) {
                SubProceso proceso = colaProcesos.get(i);
                System.out.print((i + 1) + ". " + proceso.tipo);
                
                // Mostrar detalles específicos según el tipo de proceso
                if (proceso instanceof ContarLetras) {
                    ContarLetras contarLetras = (ContarLetras) proceso;
                    System.out.print(" - Palabra: '" + contarLetras.palabra + "'");
                } else if (proceso instanceof MostrarNumeros) {
                    MostrarNumeros mostrarNumeros = (MostrarNumeros) proceso;
                    System.out.print(" - Hasta el número: " + mostrarNumeros.numeroFinal);
                } else if (proceso instanceof RepetirPalabra) {
                    RepetirPalabra repetirPalabra = (RepetirPalabra) proceso;
                    System.out.print(" - Palabra: '" + repetirPalabra.palabra + 
                                    "', Veces: " + repetirPalabra.veces);
                }
                System.out.println();
            }
        }
    }
    
    //Mostrara la tercera seleccion del usuario
    public void Ejecutar_procesos() {
        //en el caso de estar la cola vacia mostrara que no se pudo ejecutar, pero en el contrario se realizaran los procesos dentro de la cola
        if (colaProcesos.isEmpty()) {
            System.out.println("No hay procesos para ejecutar.");
        } else {
            System.out.println("     Ejecutando    ");
            for (SubProceso p : colaProcesos) {
                act.ejecutarProceso(p);
            }
            //al terminar se limpiara la cola  y regresara al inicio y se vaciara su contenido
            colaProcesos.clear();
            
            System.out.println("Todos los procesos han sido ejecutados y la cola se ha vaciado.");
        }
    }
}