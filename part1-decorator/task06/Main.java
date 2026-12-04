public class Main {
    public static void main(String[] args) {
        HttpClient core = new CoreHttpClient(2);
        HttpClient resilientClient = new RetryBackoffDecorator(
                new BearerAuthDecorator(
                        new RequestMetricsDecorator(core),
                        "eyJhbGciOiJIUzI1NiJ9.secret"
                ),
                4,
                100
        );

        HttpRequest request = new HttpRequest("GET", "https://api.example.com/v1/orders");
        HttpResponse response = resilientClient.execute(request);

        System.out.println("\nFinal Response (" + response.getStatusCode() + "): " + response.getBody());
    }
}