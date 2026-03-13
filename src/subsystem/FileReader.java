package subsystem;

import java.io.BufferedReader;
import java.io.IOException;

public class FileReader {

    public String readFile(String filePath) {
        StringBuilder content = new StringBuilder();

        try (BufferedReader br = new BufferedReader(new java.io.FileReader(filePath))) {
            String line;

            while ((line = br.readLine()) != null) {
                content.append(line);
            }

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }

        return content.toString();
    }
}