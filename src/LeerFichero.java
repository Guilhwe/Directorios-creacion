import java.io.File;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LeerFichero { 
    public static void leerFichero(String nombreDirectorio, String nombreFichero) {  
        String rutaDirectorio = CrearDirectorio.getRutaEscritorio() + File.separator + nombreDirectorio;
        File fichero = new File(rutaDirectorio, nombreFichero);
        
        if (fichero.exists()) {
            System.out.println("Leyendo fichero: " + fichero.getAbsolutePath());
            System.out.println("\nContenido del fichero:");
            System.out.println("--------------------");
            
            try (BufferedReader br = new BufferedReader(new FileReader(fichero))) {
                String linea;
                while ((linea = br.readLine()) != null) {
                    System.out.println(linea);
                }
                System.out.println("--------------------");
            } catch (IOException e) {
                System.out.println("Error al leer el fichero: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            System.out.println("Error: El fichero no existe en: " + fichero.getAbsolutePath());
        }
    }
}
