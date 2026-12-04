public class RetryBackoffDecorator extends HttpClientDecorator {
    private final int maxAttempts;
    private final long initialBackoffMs;

    public RetryBackoffDecorator(HttpClient delegate, int maxAttempts, long initialBackoffMs) {
        super(delegate);
        this.maxAttempts = maxAttempts;
        this.initialBackoffMs = initialBackoffMs;
    }

    @Override
    public HttpResponse execute(HttpRequest request) {
        RuntimeException lastException = null;

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            try {
                System.out.println("[Retry] Attempt " + attempt + " of " + maxAttempts);
                return delegate.execute(request);
            } catch (RuntimeException ex) {
                lastException = ex;
                if (attempt == maxAttempts) {
                    break;
                }
                long sleepMs = initialBackoffMs * (1L << (attempt - 1));
                System.out.println("[Retry] Waiting " + sleepMs + " ms before next attempt...");
                try {
                    Thread.sleep(sleepMs);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    throw new RuntimeException("Retry interrupted", ie);
                }
            }
        }
        throw lastException;
    }
}