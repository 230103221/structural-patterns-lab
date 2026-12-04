public class BearerAuthDecorator extends HttpClientDecorator {
    private final String token;

    public BearerAuthDecorator(HttpClient delegate, String token) {
        super(delegate);
        this.token = token;
    }

    @Override
    public HttpResponse execute(HttpRequest request) {
        HttpRequest authedRequest = request.withHeader("Authorization", "Bearer " + token);
        System.out.println("[Auth] Injected Bearer token for " + authedRequest.getUrl());
        return delegate.execute(authedRequest);
    }
}