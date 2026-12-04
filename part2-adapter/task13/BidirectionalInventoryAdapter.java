public class BidirectionalInventoryAdapter implements ModernInventoryService, LegacyErpSystem {
    private final CrmInventoryEngine crm;
    private final LegacyErpEngine erp;

    // Флаг защиты от рекурсивного зацикливания при синхронизации
    private boolean syncing = false;

    public BidirectionalInventoryAdapter(CrmInventoryEngine crm, LegacyErpEngine erp) {
        this.crm = crm;
        this.erp = erp;
        this.crm.setSyncListener(this);
        this.erp.setSyncListener(this);
    }

    @Override
    public void updateStockFromCrm(String skuJsonDto) {
        if (syncing) {
            return;
        }
        try {
            syncing = true;
            String sku = extractJsonString(skuJsonDto, "sku");
            int qty = extractJsonInt(skuJsonDto, "qty");
            erp.applySyncedRecord(sku, qty);
        } finally {
            syncing = false;
        }
    }

    @Override
    public String getCrmStockJson(String sku) {
        return String.format("{\"sku\":\"%s\",\"qty\":%d}", sku, crm.getQuantity(sku));
    }

    @Override
    public void postFixedWidthRecord(String fixedWidthRecord) {
        if (syncing) {
            return;
        }
        if (fixedWidthRecord == null || fixedWidthRecord.length() < 16) {
            throw new IllegalArgumentException("Invalid fixed-width ERP record: " + fixedWidthRecord);
        }
        try {
            syncing = true;
            String sku = fixedWidthRecord.substring(0, 10).trim();
            int qty = Integer.parseInt(fixedWidthRecord.substring(10, 16).trim());
            crm.applySyncedStock(sku, qty);
        } finally {
            syncing = false;
        }
    }

    @Override
    public String readFixedWidthRecord(String sku) {
        return erp.getFormattedRecord(sku);
    }

    private String extractJsonString(String json, String key) {
        String marker = "\"" + key + "\":\"";
        int start = json.indexOf(marker) + marker.length();
        int end = json.indexOf("\"", start);
        return json.substring(start, end);
    }

    private int extractJsonInt(String json, String key) {
        String marker = "\"" + key + "\":";
        int start = json.indexOf(marker) + marker.length();
        int end = json.indexOf("}", start);
        return Integer.parseInt(json.substring(start, end).trim());
    }
}