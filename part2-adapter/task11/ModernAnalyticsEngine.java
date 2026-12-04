public class ModernAnalyticsEngine implements JsonAnalyticsConsumer {
    @Override
    public void consumeJsonEvent(String jsonPayload) {
        System.out.println("[ModernAnalyticsEngine] Ingested JSON Event:\n" + jsonPayload);
    }
}