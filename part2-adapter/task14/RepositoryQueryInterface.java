import java.util.List;

public interface RepositoryQueryInterface {
    PagedResult<DomainUserEntity> findByFilters(List<FilterPredicate> predicates, String pageToken, int pageSize);
}