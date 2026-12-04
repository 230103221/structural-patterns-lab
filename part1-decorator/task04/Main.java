public class Main {
    private static Notifier buildAlertPipeline(String severity) {
        Notifier pipeline = new InAppNotifier("oncall_engineer");

        if ("WARNING".equalsIgnoreCase(severity) || "CRITICAL".equalsIgnoreCase(severity)) {
            pipeline = new EmailNotifierDecorator(pipeline, "devops@company.com");
            pipeline = new SlackWebhookDecorator(pipeline, "ops-alerts");
        }

        if ("CRITICAL".equalsIgnoreCase(severity)) {
            pipeline = new SmsNotifierDecorator(pipeline, "+7-701-555-0199");
        }

        return pipeline;
    }

    public static void main(String[] args) {
        System.out.println("=== 1. INFO Incident ===");
        buildAlertPipeline("INFO").send("Scheduled backup completed successfully.");

        System.out.println("\n=== 2. WARNING Incident ===");
        buildAlertPipeline("WARNING").send("High memory usage detected on worker-03 (85%).");

        System.out.println("\n=== 3. CRITICAL Incident ===");
        buildAlertPipeline("CRITICAL").send("Primary database connection lost!");
    }
}