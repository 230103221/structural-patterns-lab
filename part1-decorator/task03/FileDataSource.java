import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileDataSource implements DataSource {
    private final Path filePath;

    public FileDataSource(String fileName) {
        this.filePath = Path.of(fileName);
    }

    @Override
    public void writeData(String payload) {
        try {
            Files.writeString(filePath, payload, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("Failed to write file: " + filePath, e);
        }
    }

    @Override
    public String readData() {
        try {
            return Files.readString(filePath, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("Failed to read file: " + filePath, e);
        }
    }
}