import java.util.List;

public class PagedResult<T> {
    private final List<T> items;
    private final String nextPageToken;

    public PagedResult(List<T> items, String nextPageToken) {
        this.items = items;
        this.nextPageToken = nextPageToken;
    }

    public List<T> getItems() {
        return items;
    }

    public String getNextPageToken() {
        return nextPageToken;
    }
}