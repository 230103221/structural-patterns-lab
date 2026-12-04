import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map;

public class NoSqlRepositoryAdapter implements RepositoryQueryInterface {
    private final NoSqlDocumentDriver driver;

    public NoSqlRepositoryAdapter(NoSqlDocumentDriver driver) {
        this.driver = driver;
    }

    @Override
    public PagedResult<DomainUserEntity> findByFilters(List<FilterPredicate> predicates, String pageToken, int pageSize) {
        String docQuery = translatePredicatesToDocSyntax(predicates);
        long numericOffset = decodeCursorToken(pageToken);

        NoSqlDocumentDriver.CursorBatch batch = driver.executeDocQuery(docQuery, numericOffset, pageSize);

        List<DomainUserEntity> entities = new ArrayList<>();
        for (NoSqlDocumentDriver.RawDocument doc : batch.docs) {
            entities.add(mapAndFlattenDocument(doc));
        }

        String nextToken = encodeCursorToken(batch.nextNumericCursor);
        return new PagedResult<>(entities, nextToken);
    }

    private String translatePredicatesToDocSyntax(List<FilterPredicate> predicates) {
        if (predicates == null || predicates.isEmpty()) {
            return "{}";
        }
        List<String> clauses = new ArrayList<>();
        for (FilterPredicate p : predicates) {
            String op = switch (p.getOperator()) {
                case ">" -> "$gt";
                case "<" -> "$lt";
                default -> "$eq";
            };
            clauses.add(String.format("%s: {%s: %s}", p.getField(), op, p.getValue()));
        }
        return "{" + String.join(", ", clauses) + "}";
    }

    @SuppressWarnings("unchecked")
    private DomainUserEntity mapAndFlattenDocument(NoSqlDocumentDriver.RawDocument doc) {
        Map<String, Object> f = doc.fields;
        String id = String.valueOf(f.get("_id"));
        String name = String.valueOf(f.get("full_name"));
        int age = (int) f.get("age");

        // Выравнивание вложенного массива ролей в единую плоскую строку через запятую
        List<String> rolesArray = (List<String>) f.getOrDefault("roles", List.of());
        String flattenedRoles = String.join(",", rolesArray);

        return new DomainUserEntity(id, name, age, flattenedRoles);
    }

    private long decodeCursorToken(String token) {
        if (token == null || token.isBlank()) {
            return 0L;
        }
        String decoded = new String(Base64.getDecoder().decode(token), StandardCharsets.UTF_8);
        return Long.parseLong(decoded.replace("offset:", ""));
    }

    private String encodeCursorToken(long numericCursor) {
        if (numericCursor < 0) {
            return null;
        }
        return Base64.getEncoder().encodeToString(("offset:" + numericCursor).getBytes(StandardCharsets.UTF_8));
    }
}