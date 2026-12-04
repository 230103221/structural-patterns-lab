import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws Exception {
        String fileName = "secret_records.dat";
        String originalData = "Account: 4400-8821-9910 | Balance: $15,400.00 | Status: ACTIVE";

        // Цепочка: Encryption -> Compression -> FileDataSource
        // При записи: сначала шифруем, потом сжимаем, потом пишем в файл.
        // При чтении: сначала читаем из файла, потом разжимаем, потом расшифровываем.
        DataSource plainFile = new FileDataSource(fileName);
        DataSource secureStream = new EncryptionDecorator(
                                      new CompressionDecorator(plainFile));

        secureStream.writeData(originalData);

        System.out.println("- Original ----------------");
        System.out.println(originalData);

        System.out.println("\n- Raw File Content (Compressed + Encrypted) -");
        System.out.println(plainFile.readData());

        System.out.println("\n- Decoded Round-Trip ------");
        String restored = secureStream.readData();
        System.out.println(restored);
        System.out.println("Integrity match: " + originalData.equals(restored));

        // Удаляем временный тестовый файл, чтобы не засорять репозиторий
        Files.deleteIfExists(Path.of(fileName));
    }
}