import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class NoSqlDocumentDriver {
    public static class RawDocument {
        public final Map<String, Object> fields;

        public RawDocument(Map<String, Object> fields) {
            this.fields = fields;
        }
    }

    public static class CursorBatch {
        public final List<RawDocument> docs;
        public final long nextNumericCursor; // -1 означает конец выборки

        public CursorBatch(List<RawDocument> docs, long nextNumericCursor) {
            this.docs = docs;
            this.nextNumericCursor = nextNumericCursor;
        }
    }

    private final List<RawDocument> collection = List.of(
            new RawDocument(Map.of("_id", "u1", "full_name", "Aigerim S.", "age", 28, "roles", List.of("ADMIN", "AUDITOR"))),
            new RawDocument(Map.of("_id", "u2", "full_name", "Timur K.", "age", 22, "roles", List.of("VIEWER"))),
            new RawDocument(Map.of("_id", "u3", "full_name", "Dana M.", "age", 34, "roles", List.of("EDITOR", "APPROVER"))),
            new RawDocument(Map.of("_id", "u4", "full_name", "Ruslan B.", "age", 29, "roles", List.of("EDITOR")))
    );

    // Ожидает специфический BSON-подобный запрос вида "{age: {$gt: 25}}" и числовой оффсет
    public CursorBatch executeDocQuery(String mongoLikeFilter, long numericOffset, int limit) {
        System.out.printf("[NoSqlDriver] Executing filter=%s | offset=%d | limit=%d%n",
                mongoLikeFilter, numericOffset, limit);

        List<RawDocument> matched = new ArrayList<>();
        for (RawDocument doc : collection) {
            if (matchesSimpleAgeFilter(doc, mongoLikeFilter)) {
                matched.add(doc);
            }
        }

        int start = (int) Math.min(numericOffset, matched.size());
        int end = Math.min(start + limit, matched.size());
        List<RawDocument> slice = matched.subList(start, end);

        long nextCursor = (end < matched.size()) ? end : -1L;
        return new CursorBatch(slice, nextCursor);
    }

    private boolean matchesSimpleAgeFilter(RawDocument doc, String filter) {
        if (!filter.contains("age")) {
            return true;
        }
        int age = (int) doc.fields.get("age");
        if (filter.contains("$gt:")) {
            int threshold = Integer.parseInt(filter.replaceAll(".*\\$gt:\\s*(\\d+).*", "$1"));
            return age > threshold;
        }
        return true;
    }
}