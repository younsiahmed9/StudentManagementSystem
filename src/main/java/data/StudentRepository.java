package data;

import model.Student;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class StudentRepository {
    private final Map<Integer, Student> students = new HashMap<>();
    private final AtomicInteger idGenerator = new AtomicInteger(1);

    // Create
    public Student save(Student student) {
        if (student.getId() == 0) {
            student.setId(idGenerator.getAndIncrement());
        }
        students.put(student.getId(), student);
        return student;
    }

    // Read
    public Optional<Student> findById(int id) {
        return Optional.ofNullable(students.get(id));
    }

    public List<Student> findAll() {
        return new ArrayList<>(students.values());
    }

    public List<Student> findByCourse(String course) {
        return students.values().stream()
                .filter(student -> student.getCourse().equalsIgnoreCase(course))
                .toList();
    }

    // Update
    public boolean update(Student student) {
        if (students.containsKey(student.getId())) {
            students.put(student.getId(), student);
            return true;
        }
        return false;
    }

    // Delete
    public boolean delete(int id) {
        return students.remove(id) != null;
    }

    public int count() {
        return students.size();
    }
}