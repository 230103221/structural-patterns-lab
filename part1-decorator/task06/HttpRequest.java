import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class HttpRequest {
    private final String method;
    private final String url;
    private final Map<String, String> headers;

    public HttpRequest(String method, String url) {
        this(method, url, new HashMap<>());
    }

    private HttpRequest(String method, String url, Map<String, String> headers) {
        this.method = method;
        this.url = url;
        this.headers = new HashMap<>(headers);
    }

    public HttpRequest withHeader(String key, String value) {
        Map<String, String> updated = new HashMap<>(this.headers);
        updated.put(key, value);
        return new HttpRequest(this.method, this.url, updated);
    }

    public String getMethod() {
        return method;
    }

    public String getUrl() {
        return url;
    }

    public Map<String, String> getHeaders() {
        return Collections.unmodifiableMap(headers);
    }
}