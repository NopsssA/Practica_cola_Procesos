package Colas;



public class Actividades {
    
    public void ejecutarProceso(SubProceso proceso) {
        proceso.ejecutar();
    }
}

// Clases abstractas y concretas para los subprocesos
abstract class SubProceso {
    String tipo;
    abstract void ejecutar();
}

class ContarLetras extends SubProceso {
    String palabra;

    ContarLetras(String palabra) {
        this.tipo = "Contar Letras";
        this.palabra = palabra;
    }

    @Override
    void ejecutar() {
        System.out.println("La palabra '" + palabra + "' tiene " + palabra.length() + " letras.");
    }
}

class MostrarNumeros extends SubProceso {
    int numeroFinal;

    MostrarNumeros(int numeroFinal) {
        this.tipo = "Mostrar Números";
        this.numeroFinal = numeroFinal;
    }

    @Override
    void ejecutar() {
        System.out.print("Números del 1 al " + numeroFinal + ": ");
        for (int i = 1; i <= numeroFinal; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
}

class RepetirPalabra extends SubProceso {
    String palabra;
    int veces;

    RepetirPalabra(String palabra, int veces) {
        this.tipo = "Repetir Palabra";
        this.palabra = palabra;
        this.veces = veces;
    }

    @Override
    void ejecutar() {
        System.out.print("La palabra '" + palabra + "' repetida " + veces + " veces: ");
        for (int i = 0; i < veces; i++) {
            System.out.print(palabra + " ");
        }
        System.out.println();
    }
}
