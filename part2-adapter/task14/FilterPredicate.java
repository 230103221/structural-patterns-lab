public class FilterPredicate {
    private final String field;
    private final String operator; // "=", ">", "<"
    private final Object value;

    public FilterPredicate(String field, String operator, Object value) {
        this.field = field;
        this.operator = operator;
        this.value = value;
    }

    public String getField() {
        return field;
    }

    public String getOperator() {
        return operator;
    }

    public Object getValue() {
        return value;
    }
}