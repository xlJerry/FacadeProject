package subsystem;

import java.io.BufferedWriter;
import java.io.IOException;

public class FileWriter {

    public void writeFile(String filePath, String content) {
        try (BufferedWriter bw = new BufferedWriter(new java.io.FileWriter(filePath))) {
            bw.write(content);
        } catch (IOException e) {
            System.out.println("Error al escribir el archivo: " + e.getMessage());
        }
    }
}