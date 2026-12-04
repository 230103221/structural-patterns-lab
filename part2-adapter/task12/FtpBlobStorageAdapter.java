import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class FtpBlobStorageAdapter implements BlobStorage {
    private final LegacyFtpClient ftpClient;
    private final String host;
    private final int port;
    private final String username;
    private final String password;

    public FtpBlobStorageAdapter(LegacyFtpClient ftpClient, String host, int port, String username, String password) {
        this.ftpClient = ftpClient;
        this.host = host;
        this.port = port;
        this.username = username;
        this.password = password;
    }

    @Override
    public void upload(String bucket, String key, byte[] data) {
        try {
            ftpClient.connect(host, port, username, password);
            String[] pathParts = translatePath(bucket, key);
            ftpClient.changeWorkingDirectory(pathParts[0]);

            try (BufferedInputStream bufferedIn = new BufferedInputStream(new ByteArrayInputStream(data))) {
                ftpClient.storeFileStream(pathParts[1], bufferedIn);
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload object to FTP storage", e);
        } finally {
            ftpClient.disconnect();
        }
    }

    @Override
    public byte[] download(String bucket, String key) {
        try {
            ftpClient.connect(host, port, username, password);
            String[] pathParts = translatePath(bucket, key);
            ftpClient.changeWorkingDirectory(pathParts[0]);

            ByteArrayOutputStream rawOut = new ByteArrayOutputStream();
            try (BufferedOutputStream bufferedOut = new BufferedOutputStream(rawOut)) {
                ftpClient.retrieveFileStream(pathParts[1], bufferedOut);
            }
            return rawOut.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException("Failed to download object from FTP storage", e);
        } finally {
            ftpClient.disconnect();
        }
    }


    private String[] translatePath(String bucket, String key) {
        int lastSlash = key.lastIndexOf('/');
        if (lastSlash == -1) {
            return new String[]{"/storage/" + bucket, key};
        }
        String subDir = key.substring(0, lastSlash);
        String fileName = key.substring(lastSlash + 1);
        return new String[]{"/storage/" + bucket + "/" + subDir, fileName};
    }
}