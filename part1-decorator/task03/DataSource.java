public interface DataSource {
    void writeData(String payload);
    String readData();
}