package prueba2parcial2;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class GestorTareas {

    private int numeroTareas = 1;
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
            fw.write(numeroTareas + ". [] " + texto + "\n");
            System.out.println("? Tarea agregada: " + texto);
            fw.close();

            numeroTareas++;
            return true;
        } catch (IOException e) {
            System.out.println("Error al añadir la tarea: " + e.getMessage());
            return false;
        }
    }

    public String mostrarTareas() {
        String contenido = "";

        try (FileReader fr = new FileReader(path)) {
            int caracter;

            while ((caracter = fr.read()) != -1) {
                contenido += ((char) caracter);
            }

            return contenido;

        } catch (IOException e) {
            System.out.println("Error al leer archivo: " + e.getMessage());
            return null;
        }
    }

    public void completarTarea(int numero) {
        try {
            String contenido;
            try (FileReader fr = new FileReader(gestorTarea)) {
                contenido = "";
                int ch;
                while ((ch = fr.read()) != -1) {
                    contenido += (char) ch;
                }
            }

            String buscarTarea = numero + ". [ ]";
            String marcarTarea = numero + ". [V]";

            if (contenido.contains(buscarTarea)) {
                contenido = contenido.replace(buscarTarea, marcarTarea);

                try (FileWriter fw = new FileWriter(gestorTarea)) {
                    fw.write(contenido);
                }

                System.out.println("V Tarea " + numero + " completada.");
            } else {
                System.out.println("No se encontró la tarea " + numero);
            }

        } catch (IOException e) {
            System.out.println("Error al completar tarea: " + e.getMessage());
        }
    }

}
