package prueba2parcial2;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class GestorTareas {

    private final File gestorTarea;
    private String path = "gestorTarea.txt";

    public GestorTareas() {
        gestorTarea = new File(path);

        try {
            if (!gestorTarea.exists()) {
                gestorTarea.createNewFile();
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
    
    public boolean agregarTarea(String texto) {
        if (texto.trim().isEmpty()) {
            System.out.println("Error: texto está vacío.");
            return false;
        }
        
        try (FileWriter fw = new FileWriter(gestorTarea, true)) {
                fw.write(texto + "\n");
                System.out.println("? Tarea agregada: " + texto);
                fw.close();
                return true;
            } catch (IOException e) {
                System.out.println("Error al añadir la tarea: " + e.getMessage());
                return false;
            }
    }
    
    public boolean mostrarTarea() {
        try (FileReader fr = new FileReader(path)) {

            } catch (IOException e) {
                System.out.println("Error al leer archivo: " + e.getMessage());
                return null;
            }
    }
}
