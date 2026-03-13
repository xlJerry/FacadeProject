package facade;

import subsystem.FileReader;
import subsystem.FileWriter;
import subsystem.FileEncryptor;

public class FileFacade {

    private static FileFacade instance;

    private FileReader fileReader;
    private FileWriter fileWriter;
    private FileEncryptor fileEncryptor;

    private FileFacade() {
        fileReader = new FileReader();
        fileWriter = new FileWriter();
        fileEncryptor = new FileEncryptor();
    }

    public static FileFacade getInstance() {
        if (instance == null) {
            instance = new FileFacade();
        }
        return instance;
    }

    public void writeEncryptedFile(String filePath, String content) {
        String encryptedContent = fileEncryptor.encrypt(content);
        fileWriter.writeFile(filePath, encryptedContent);
    }

    public String readDecryptedFile(String filePath) {
        String encryptedContent = fileReader.readFile(filePath);
        return fileEncryptor.decrypt(encryptedContent);
    }
}