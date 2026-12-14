import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StudentManager {
    private final List<Student> students = new ArrayList<>();
    private final Path dataFile;

    public StudentManager(String fileName) {
        dataFile = Path.of(fileName);
        load();
    }

    public boolean add(Student student) {
        if (findById(student.getId()).isPresent()) return false;
        students.add(student);
        save();
        return true;
    }

    public boolean update(int id, String name, String email, String course) {
        Optional<Student> found = findById(id);
        if (found.isEmpty()) return false;
        found.get().update(name, email, course);
        save();
        return true;
    }

    public boolean delete(int id) {
        boolean removed = students.removeIf(s -> s.getId() == id);
        if (removed) save();
        return removed;
    }

    public Optional<Student> findById(int id) {
        return students.stream().filter(s -> s.getId() == id).findFirst();
    }

    public List<Student> getAllSorted() {
        return students.stream()
                .sorted(Comparator.comparing(Student::getName, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    public List<Student> searchByName(String query) {
        String q = query.toLowerCase();
        return students.stream()
                .filter(s -> s.getName().toLowerCase().contains(q))
                .sorted(Comparator.comparing(Student::getName, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    private void load() {
        if (!Files.exists(dataFile)) return;
        try {
            for (String line : Files.readAllLines(dataFile)) {
                if (!line.isBlank()) {
                    try { students.add(Student.fromDataLine(line)); }
                    catch (RuntimeException ex) {
                        System.err.println("Skipping invalid data record: " + line);
                    }
                }
            }
        } catch (IOException ex) {
            System.err.println("Could not load student data: " + ex.getMessage());
        }
    }

    private void save() {
        List<String> lines = students.stream()
                .map(Student::toDataLine)
                .collect(Collectors.toList());
        try {
            Files.write(dataFile, lines, StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException ex) {
            System.err.println("Could not save student data: " + ex.getMessage());
        }
    }
}
