public interface BlobStorage {
    void upload(String bucket, String key, byte[] data);
    byte[] download(String bucket, String key);
}