public class Main {
    public static void main(String[] args) {
        XmlStockTicker legacyXmlService = new XmlStockTicker();
        JsonAnalyticsConsumer modernConsumer = new ModernAnalyticsEngine();

        XmlFeedAdapter adapter = new XmlFeedAdapter(legacyXmlService, modernConsumer);
        adapter.syncFeedToAnalytics();
    }
}