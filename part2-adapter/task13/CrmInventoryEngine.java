import java.util.HashMap;
import java.util.Map;

public class CrmInventoryEngine {
    private final Map<String, Integer> stockBySku = new HashMap<>();
    private ModernInventoryService syncListener;

    public void setSyncListener(ModernInventoryService syncListener) {
        this.syncListener = syncListener;
    }

    public void changeStock(String sku, int quantity) {
        stockBySku.put(sku, quantity);
        String jsonDto = String.format("{\"sku\":\"%s\",\"qty\":%d}", sku, quantity);
        System.out.println("[CRM] Stock updated -> " + jsonDto);
        if (syncListener != null) {
            syncListener.updateStockFromCrm(jsonDto);
        }
    }

    public void applySyncedStock(String sku, int quantity) {
        stockBySku.put(sku, quantity);
        System.out.printf("[CRM] Synced from ERP -> {\"sku\":\"%s\",\"qty\":%d}%n", sku, quantity);
    }

    public int getQuantity(String sku) {
        return stockBySku.getOrDefault(sku, 0);
    }
}