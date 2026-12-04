public abstract class HttpClientDecorator implements HttpClient {
    protected final HttpClient delegate;

    public HttpClientDecorator(HttpClient delegate) {
        this.delegate = delegate;
    }

    @Override
    public HttpResponse execute(HttpRequest request) {
        return delegate.execute(request);
    }
}