import java.io.File;
public class BorrarFichero {    
    public static void borrarFichero(String nombreDirectorio, String nombreFichero) {  
        String rutaDirectorio = CrearDirectorio.getRutaEscritorio() + File.separator + nombreDirectorio;
        File fichero = new File(rutaDirectorio, nombreFichero);
        
        if (fichero.exists()) {
            if (fichero.delete()) {
                System.out.println("Fichero eliminado en: " + fichero.getAbsolutePath());
            } else {
                System.out.println("No se pudo eliminar el fichero en: " + fichero.getAbsolutePath());
            }
        } else {
            System.out.println("El fichero no existe en: " + fichero.getAbsolutePath());
        }
    }
//notacion sin mas para comprobar cambios


}
