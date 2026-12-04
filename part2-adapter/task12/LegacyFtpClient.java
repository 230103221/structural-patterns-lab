import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

public class LegacyFtpClient {
    private boolean connected = false;
    private String currentDirectory = "/";
    private final Map<String, byte[]> remoteFileSystem = new HashMap<>();

    public void connect(String host, int port, String user, String password) {
        System.out.printf("[FTP] Connecting to %s:%d as '%s'...%n", host, port, user);
        this.connected = true;
    }

    public void disconnect() {
        if (connected) {
            System.out.println("[FTP] Session closed.");
            this.connected = false;
            this.currentDirectory = "/";
        }
    }

    public void changeWorkingDirectory(String dirPath) {
        ensureConnected();
        this.currentDirectory = dirPath.endsWith("/") ? dirPath : dirPath + "/";
        System.out.println("[FTP] CWD -> " + this.currentDirectory);
    }

    public void storeFileStream(String remoteFileName, InputStream inputStream) throws IOException {
        ensureConnected();
        String fullPath = currentDirectory + remoteFileName;
        byte[] content = inputStream.readAllBytes();
        remoteFileSystem.put(fullPath, content);
        System.out.printf("[FTP] STOR %s (%d bytes)%n", fullPath, content.length);
    }

    public void retrieveFileStream(String remoteFileName, OutputStream outputStream) throws IOException {
        ensureConnected();
        String fullPath = currentDirectory + remoteFileName;
        byte[] content = remoteFileSystem.get(fullPath);
        if (content == null) {
            throw new IOException("550 File not found on FTP server: " + fullPath);
        }
        outputStream.write(content);
        outputStream.flush();
        System.out.printf("[FTP] RETR %s (%d bytes)%n", fullPath, content.length);
    }

    private void ensureConnected() {
        if (!connected) {
            throw new IllegalStateException("FTP error 530: Not logged in / no active session");
        }
    }
}