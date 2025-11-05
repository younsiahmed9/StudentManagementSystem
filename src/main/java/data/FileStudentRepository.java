package data;

import model.Student;
import java.util.*;
import java.io.*;
import java.nio.file.*;

public class FileStudentRepository {
    private final String FILE_PATH = "students.dat";
    private final Map<Integer, Student> students = new HashMap<>();
    private int nextId = 1;

    public FileStudentRepository() {
        loadFromFile();
    }

    // Create
    public Student save(Student student) {
        if (student.getId() == 0) {
            student.setId(nextId++);
        }
        students.put(student.getId(), student);
        saveToFile();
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
            saveToFile();
            return true;
        }
        return false;
    }

    // Delete
    public boolean delete(int id) {
        boolean removed = students.remove(id) != null;
        if (removed) {
            saveToFile();
        }
        return removed;
    }

    public int count() {
        return students.size();
    }

    // File operations
    private void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(FILE_PATH))) {
            oos.writeObject(new ArrayList<>(students.values()));
        } catch (IOException e) {
            System.err.println("Error saving students: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(FILE_PATH))) {
            List<Student> loadedStudents = (List<Student>) ois.readObject();
            students.clear();
            for (Student student : loadedStudents) {
                students.put(student.getId(), student);
                if (student.getId() >= nextId) {
                    nextId = student.getId() + 1;
                }
            }
        } catch (FileNotFoundException e) {
            // File doesn't exist yet - first run
            System.out.println("No existing data file found. Starting fresh.");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading students: " + e.getMessage());
        }
    }
}