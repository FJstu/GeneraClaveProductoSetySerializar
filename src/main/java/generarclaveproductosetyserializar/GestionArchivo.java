package generarclaveproductosetyserializar;

import java.io.*;
import java.util.Set;

public class GestionArchivo {

    public static void guardarClaves(Set<Clave> clavesGeneradas) {
        try (FileOutputStream fileOutput = new FileOutputStream("claves.ser");
             ObjectOutputStream output = new ObjectOutputStream(fileOutput)) {
            output.writeObject(clavesGeneradas);
        }  catch (IOException e) {
            System.out.println("Error al guardar: "+e.getMessage());
        }
    }

    public static Set<Clave> cargarClaves() {
        Set<Clave> claves = null;
        try (FileInputStream fileInput = new FileInputStream("claves.ser");
             ObjectInputStream input = new ObjectInputStream(fileInput)) {
            claves = (Set<Clave>) input.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al cargar: "+e.getMessage());
        }
        return claves;
    }
}
