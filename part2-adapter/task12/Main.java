import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) {
        LegacyFtpClient legacyFtp = new LegacyFtpClient();
        BlobStorage cloudStorage = new FtpBlobStorageAdapter(
                legacyFtp, "ftp.internal.corp", 21, "svc_storage", "s3cr3t"
        );

        String payload = "{\"invoiceId\": 1042, \"amount\": 499.99}";
        byte[] uploadBytes = payload.getBytes(StandardCharsets.UTF_8);

        System.out.println("=== 1. Uploading Blob ===");
        cloudStorage.upload("finance-bucket", "2026/12/inv-1042.json", uploadBytes);

        System.out.println("\n=== 2. Downloading Blob ===");
        byte[] downloadedBytes = cloudStorage.download("finance-bucket", "2026/12/inv-1042.json");
        System.out.println("Restored Content: " + new String(downloadedBytes, StandardCharsets.UTF_8));
    }
}