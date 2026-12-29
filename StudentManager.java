import java.io.*;
import java.util.*;

public class StudentManager {
    private HashMap<Integer, Student> students = new HashMap<>();
    private static final String FILE_NAME = "students.txt";

    public void addStudent(Student s) {
        if (students.containsKey(s.getId())) {
            throw new IllegalArgumentException("ID already exists: " + s.getId());
        }
        students.put(s.getId(), s);
    }

    public Student findStudent(int id) throws StudentNotFoundException {
        Student s = students.get(id);
        if (s == null) throw new StudentNotFoundException("No student with ID " + id);
        return s;
    }

    public void updateStudent(int id, double marks) throws StudentNotFoundException {
        findStudent(id).setMarks(marks);
    }

    public void updateStudent(int id, String name, String course, double marks)
            throws StudentNotFoundException {
        Student s = findStudent(id);
        s.setName(name);
        s.setCourse(course);
        s.setMarks(marks);
    }

    public void deleteStudent(int id) throws StudentNotFoundException {
        findStudent(id);
        students.remove(id);
    }

    public void viewAll() {
        if (students.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        System.out.println("ID | Name | Course | Marks");
        for (Student s : students.values()) System.out.println(s);
    }

    public Collection<Student> getAll() { return students.values(); }

    public void saveToFile() throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students.values()) {
                bw.write(s.getId() + "," + s.getName() + "," + s.getCourse() + "," + s.getMarks());
                bw.newLine();
            }
        }
    }

    public void loadFromFile() throws IOException {
        File f = new File(FILE_NAME);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                students.put(Integer.parseInt(p[0]),
                    new Student(Integer.parseInt(p[0]), p[1], p[2], Double.parseDouble(p[3])));
            }
        }
    }
}
