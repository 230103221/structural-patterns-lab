public class DomainUserEntity {
    private final String id;
    private final String fullName;
    private final int age;
    private final String flattenedRoles;

    public DomainUserEntity(String id, String fullName, int age, String flattenedRoles) {
        this.id = id;
        this.fullName = fullName;
        this.age = age;
        this.flattenedRoles = flattenedRoles;
    }

    @Override
    public String toString() {
        return String.format("User{id='%s', name='%s', age=%d, roles='%s'}",
                id, fullName, age, flattenedRoles);
    }
}