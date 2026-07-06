package iuh.fit.todolistbackend.entity.enums;


public enum SortBy {

    POSITION("position"),

    TITLE("title"),

    PRIORITY("priority"),

    DUE_DATE("dueDate"),

    CREATED_AT("createdAt"),

    UPDATED_AT("updatedAt");

    private final String field;

    SortBy(String field) {
        this.field = field;
    }

    public String getField() {
        return field;
    }
}