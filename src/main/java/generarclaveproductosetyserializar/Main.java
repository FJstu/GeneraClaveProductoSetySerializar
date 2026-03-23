package generarclaveproductosetyserializar;

import java.io.*;
import java.util.ArrayList;
import java.util.Set;

public class Main {
    public static void main() {
        GeneradorClaves generadorClaves = new GeneradorClaves();
        ArrayList<Solicitud> listaSolicitantes;

        listaSolicitantes = crearSolicitudes();
        mostrarSolicitantes(listaSolicitantes);
        System.out.println("Generando claves únicas:");
        GestionArchivo.guardarClaves(generadorClaves.generarClaves(listaSolicitantes));
        mostrarClaves(GestionArchivo.cargarClaves());
    }

    private static void mostrarClaves(Set<Clave> clavesGeneradas) {

        int contador = 1;

        System.out.println("Claves generadas: ");
        for (Clave clave : clavesGeneradas ) {
            System.out.println("Número clave " + contador);
            System.out.println("Clave: " + clave.getClave());
            contador++;
        }
    }

    private static void mostrarSolicitantes(ArrayList<Solicitud> listaSolicitantes) {
        System.out.println("Solicitantes registrados: " + listaSolicitantes.size());
        System.out.println("Lista de solicitantes: ");
        for (Solicitud solicitante: listaSolicitantes) {
            System.out.println("Solicitante: " + solicitante);
        }
        System.out.println();
    }

    private static ArrayList<Solicitud> crearSolicitudes() {
        ArrayList<Solicitud> listaSolicitantes = new ArrayList<>();
        listaSolicitantes.add(new Solicitud("Juan", "Pérez García"));
        listaSolicitantes.add(new Solicitud("María", "López Martínez"));
        listaSolicitantes.add(new Solicitud("Carlos", "Rodríguez Fernández"));
        listaSolicitantes.add(new Solicitud("Ana", "Gómez Sánchez"));
        listaSolicitantes.add(new Solicitud("Pedro", "Martín Díaz"));
        listaSolicitantes.add(new Solicitud("Laura", "Ruiz Jiménez"));
        listaSolicitantes.add(new Solicitud("Miguel", "Hernández Castro"));
        listaSolicitantes.add(new Solicitud("Elena", "Moreno Ortiz"));
        listaSolicitantes.add(new Solicitud("Francisco", "Álvarez Romero"));
        listaSolicitantes.add(new Solicitud("Isabel", "Navarro Torres"));

    return listaSolicitantes;
    }

}
