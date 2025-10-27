import java.io.File;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;
        
        do {
            System.out.print("\nElige la opcion:\n1. Crear Directorio"
                    + "\n2. Crear archivo"
                    + "\n3. Escribir en archivo"
                    + "\n4. Leer archivo"
                    + "\n5. Eliminar archivo"
                    + "\n6. Salir"
                    + "\nOpción: ");
            
            opcion = scanner.nextInt();
            scanner.nextLine();
        switch (opcion) {
            case 1:
                System.out.println("Introduce el nombre del directorio a crear:");
                String nombreDirectorio = scanner.nextLine();
                CrearDirectorio.crearDirectorio(CrearDirectorio.getRutaEscritorio() + File.separator + nombreDirectorio);
                break;
            
            case 2:
                System.out.println("Introduce el nombre del directorio existente donde crear el archivo:");
                String directorioArchivo = scanner.nextLine();
                System.out.println("Introduce el nombre del archivo a crear:");
                String nombreArchivo = scanner.nextLine();
                CrearFichero.crearFichero(directorioArchivo, nombreArchivo);
                break;
            
            case 3:
                System.out.println("Introduce el nombre del directorio:");
                String directorioEscritura = scanner.nextLine();
                System.out.println("Introduce el nombre del archivo:");
                String archivoEscritura = scanner.nextLine();
                System.out.println("Escribe el contenido a añadir:");
                String contenido = scanner.nextLine();
                EscribirFichero.escribirFichero(directorioEscritura, archivoEscritura, contenido);
                break;

            case 4:
                System.out.println("Introduce el nombre del directorio:");
                String directorioLectura = scanner.nextLine();
                System.out.println("Introduce el nombre del archivo a leer:");
                String archivoLectura = scanner.nextLine();
                LeerFichero.leerFichero(directorioLectura, archivoLectura);
                break;
            
            case 5:
                System.out.println("Introduce el nombre del directorio:");
                String directorioEliminar = scanner.nextLine();
                System.out.println("Introduce el nombre del archivo a eliminar:");
                String archivoEliminar = scanner.nextLine();
                BorrarFichero.borrarFichero(directorioEliminar, archivoEliminar);
                break;

            case 6:
                System.out.println("¡Hasta luego!");
                break;
                
            default:
                System.out.println("Opción no válida");
                break;
        }
        
        } while (opcion != 6);
        
        scanner.close();
    }
}