import java.io.File;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;

public class EscribirFichero {
    public static void escribirFichero(String nombreDirectorio, String nombreFichero, String contenido) {
        String rutaDirectorio = CrearDirectorio.getRutaEscritorio() + File.separator + nombreDirectorio;
        File fichero = new File(rutaDirectorio, nombreFichero);
        
        if (!fichero.getParentFile().exists()) {
            System.out.println("Error: El directorio no existe. Primero debe crear el directorio usando la opción 1.");
            return;
        }
        
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fichero, true))) { 
            bw.write(contenido);
            bw.newLine(); 
            System.out.println("Contenido escrito exitosamente en: " + fichero.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("Error al escribir en el fichero: " + e.getMessage());
            e.printStackTrace();
        }
    }
}