public class Main {
    public static void main(String[] args) {
        CrmInventoryEngine crm = new CrmInventoryEngine();
        LegacyErpEngine erp = new LegacyErpEngine();
        BidirectionalInventoryAdapter adapter = new BidirectionalInventoryAdapter(crm, erp);

        System.out.println("=== 1. Update triggered in Modern CRM (JSON) ===");
        crm.changeStock("LAPTOP-01", 25);
        System.out.println("ERP State Check: [" + adapter.readFixedWidthRecord("LAPTOP-01") + "]");

        System.out.println("\n=== 2. Update triggered in Legacy ERP (Fixed-Width) ===");
        erp.writeRecord("MOUSE-99", 140);
        System.out.println("CRM State Check: " + adapter.getCrmStockJson("MOUSE-99"));
    }
}