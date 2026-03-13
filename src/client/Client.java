package client;

import facade.FileFacade;

public class Client {

    public static void main(String[] args) {
        String filePath = "test.txt";
        String originalContent = "¡Hola, patrón Facade en Java!";

        FileFacade facade = FileFacade.getInstance();

        facade.writeEncryptedFile(filePath, originalContent);
        System.out.println("Contenido original escrito y cifrado en el archivo.");

        String decryptedContent = facade.readDecryptedFile(filePath);
        System.out.println("Contenido leído y descifrado del archivo:");
        System.out.println(decryptedContent);
    }
}