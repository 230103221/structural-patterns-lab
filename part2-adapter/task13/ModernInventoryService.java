public interface ModernInventoryService {
    void updateStockFromCrm(String skuJsonDto);
    String getCrmStockJson(String sku);
}