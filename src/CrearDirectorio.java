import java.io.File;

public class CrearDirectorio {  
    public static String getRutaEscritorio() {
        return System.getProperty("user.home") + File.separator + "Desktop";
    }

    public static void crearDirectorio(String ruta) {
        File directorio = new File(ruta);
        if (!directorio.exists()) {
            boolean creado = directorio.mkdirs();
            if (creado) {
                System.out.println("Directorio creado en: " + ruta);
            } else {
                System.out.println("No se pudo crear el directorio en: " + ruta);
            }
        } else {
            System.out.println("El directorio ya existe en: " + ruta);
        }
    }

}
