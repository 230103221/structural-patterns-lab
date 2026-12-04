import java.util.List;

public class Main {
    public static void main(String[] args) {
        RepositoryQueryInterface userRepo = new NoSqlRepositoryAdapter(new NoSqlDocumentDriver());

        List<FilterPredicate> filters = List.of(new FilterPredicate("age", ">", 25));

        System.out.println("=== Page 1 (size = 2) ===");
        PagedResult<DomainUserEntity> page1 = userRepo.findByFilters(filters, null, 2);
        page1.getItems().forEach(System.out::println);
        System.out.println("Next Page Token: " + page1.getNextPageToken());

        System.out.println("\n=== Page 2 (using cursor token) ===");
        PagedResult<DomainUserEntity> page2 = userRepo.findByFilters(filters, page1.getNextPageToken(), 2);
        page2.getItems().forEach(System.out::println);
        System.out.println("Next Page Token: " + page2.getNextPageToken());
    }
}