import java.io.File;
import java.io.IOException;

public class CrearFichero { 
    public static void crearFichero(String nombreDirectorio, String nombreFichero) {  
        String rutaDirectorio = CrearDirectorio.getRutaEscritorio() + File.separator + nombreDirectorio;
        File directorio = new File(rutaDirectorio);
        
        
        if (!directorio.exists()) {
            System.out.println("Error: El directorio no existe. Primero debe crear el directorio usando la opción 1.");
            return;
        }
        
        
        File fichero = new File(directorio, nombreFichero);
        try {
            if (fichero.createNewFile()) {
                System.out.println("Fichero creado en: " + fichero.getAbsolutePath());
            } else {
                System.out.println("El fichero ya existe en: " + fichero.getAbsolutePath());
            }
        } catch (IOException e) {
            System.out.println("Ocurrió un error al crear el fichero en: " + fichero.getAbsolutePath());
            e.printStackTrace();
        }
    }
}
