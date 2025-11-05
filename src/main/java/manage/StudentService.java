package manage;

import data.FileStudentRepository; // ← Change this import
import model.Student;
import java.util.List;
import java.util.Optional;

public class StudentService {
    private final FileStudentRepository repository; // ← Change this

    public StudentService() {
        this.repository = new FileStudentRepository(); // ← Change this
    }
    // Business logic for creating student
    public Student createStudent(String name, String email, String course, int semester, double gpa) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty");
        }
        if (gpa < 0 || gpa > 4.0) {
            throw new IllegalArgumentException("GPA must be between 0 and 4.0");
        }
        if (semester < 1 || semester > 12) {
            throw new IllegalArgumentException("Semester must be between 1 and 12");
        }

        Student student = new Student(0, name, email, course, semester, gpa);
        return repository.save(student);
    }

    // Business logic for updating student
    public boolean updateStudent(int id, String name, String email, String course, int semester, double gpa) {
        Optional<Student> existingStudent = repository.findById(id);
        if (existingStudent.isEmpty()) {
            return false;
        }

        if (gpa < 0 || gpa > 4.0) {
            throw new IllegalArgumentException("GPA must be between 0 and 4.0");
        }

        Student updatedStudent = new Student(id, name, email, course, semester, gpa);
        return repository.update(updatedStudent);
    }

    // Read operations
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Optional<Student> getStudentById(int id) {
        return repository.findById(id);
    }

    public List<Student> getStudentsByCourse(String course) {
        return repository.findByCourse(course);
    }

    // Delete operation
    public boolean deleteStudent(int id) {
        return repository.delete(id);
    }

    public int getStudentCount() {
        return repository.count();
    }
}