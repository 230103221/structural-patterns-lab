import java.util.HashMap;
import java.util.Map;

public class LegacyErpEngine {
    private final Map<String, Integer> erpDatabase = new HashMap<>();
    private LegacyErpSystem syncListener;

    public void setSyncListener(LegacyErpSystem syncListener) {
        this.syncListener = syncListener;
    }

    public void writeRecord(String sku, int quantity) {
        erpDatabase.put(sku, quantity);
        String record = formatFixedWidth(sku, quantity);
        System.out.println("[ERP] Record written -> [" + record + "]");
        if (syncListener != null) {
            syncListener.postFixedWidthRecord(record);
        }
    }

    public void applySyncedRecord(String sku, int quantity) {
        erpDatabase.put(sku, quantity);
        System.out.println("[ERP] Synced from CRM -> [" + formatFixedWidth(sku, quantity) + "]");
    }

    public String getFormattedRecord(String sku) {
        return formatFixedWidth(sku, erpDatabase.getOrDefault(sku, 0));
    }

    public static String formatFixedWidth(String sku, int qty) {
        return String.format("%-10s%06d", sku, qty);
    }
}