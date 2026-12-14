import java.util.Objects;

public class Student {
    private final int id;
    private String name;
    private String email;
    private String course;

    public Student(int id, String name, String email, String course) {
        this.id = id;
        this.name = requireText(name, "Name");
        this.email = requireText(email, "Email");
        this.course = requireText(course, "Course");
    }

    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " cannot be empty.");
        }
        return value.trim();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getCourse() { return course; }

    public void update(String name, String email, String course) {
        this.name = requireText(name, "Name");
        this.email = requireText(email, "Email");
        this.course = requireText(course, "Course");
    }

    // Pipe characters are disallowed so each record stays on one line.
    public String toDataLine() {
        return id + "|" + name + "|" + email + "|" + course;
    }

    public static Student fromDataLine(String line) {
        String[] parts = line.split("\\\\|", -1);
        if (parts.length != 4) throw new IllegalArgumentException("Invalid record");
        return new Student(Integer.parseInt(parts[0]), parts[1], parts[2], parts[3]);
    }

    @Override
    public String toString() {
        return String.format("%-6d %-22s %-30s %-18s", id, name, email, course);
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof Student s && id == s.id;
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}
