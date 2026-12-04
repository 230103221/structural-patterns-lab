public class CoreHttpClient implements HttpClient {
    private final int failuresBeforeSuccess;
    private int attemptCounter = 0;

    public CoreHttpClient(int failuresBeforeSuccess) {
        this.failuresBeforeSuccess = failuresBeforeSuccess;
    }

    @Override
    public HttpResponse execute(HttpRequest request) {
        attemptCounter++;
        String auth = request.getHeaders().get("Authorization");
        if (auth == null || !auth.startsWith("Bearer ")) {
            return new HttpResponse(401, "Unauthorized: Missing Bearer token");
        }

        try {
            Thread.sleep(30);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        if (attemptCounter <= failuresBeforeSuccess) {
            throw new RuntimeException("503 Service Unavailable (transient network glitch on attempt #" + attemptCounter + ")");
        }

        return new HttpResponse(200, "{\"status\":\"OK\",\"endpoint\":\"" + request.getUrl() + "\"}");
    }
}