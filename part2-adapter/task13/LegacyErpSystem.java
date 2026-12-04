public interface LegacyErpSystem {
    void postFixedWidthRecord(String fixedWidthRecord);
    String readFixedWidthRecord(String sku);
}