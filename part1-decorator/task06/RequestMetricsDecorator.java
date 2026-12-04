public class RequestMetricsDecorator extends HttpClientDecorator {
    public RequestMetricsDecorator(HttpClient delegate) {
        super(delegate);
    }

    @Override
    public HttpResponse execute(HttpRequest request) {
        long startNs = System.nanoTime();
        try {
            HttpResponse response = delegate.execute(request);
            long elapsedMs = (System.nanoTime() - startNs) / 1_000_000;
            System.out.printf("[Metrics] %s %s -> %d (%d ms)%n",
                    request.getMethod(), request.getUrl(), response.getStatusCode(), elapsedMs);
            return response;
        } catch (RuntimeException ex) {
            long elapsedMs = (System.nanoTime() - startNs) / 1_000_000;
            System.out.printf("[Metrics] %s %s -> FAILED (%d ms): %s%n",
                    request.getMethod(), request.getUrl(), elapsedMs, ex.getMessage());
            throw ex;
        }
    }
}