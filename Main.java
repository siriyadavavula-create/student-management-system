import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        try {
            manager.loadFromFile();
        } catch (Exception e) {
            System.out.println("Could not load data: " + e.getMessage());
        }

        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add  2. View All  3. Search  4. Update  5. Delete  6. Save & Exit");
            System.out.print("Choose: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("ID: ");
                        int id = Integer.parseInt(sc.nextLine());
                        System.out.print("Name: ");
                        String name = sc.nextLine();
                        System.out.print("Course: ");
                        String course = sc.nextLine();
                        System.out.print("Marks: ");
                        double marks = Double.parseDouble(sc.nextLine());
                        manager.addStudent(new Student(id, name, course, marks));
                        System.out.println("Student added.");
                        break;
                    case 2:
                        manager.viewAll();
                        break;
                    case 3:
                        System.out.print("ID: ");
                        System.out.println(manager.findStudent(Integer.parseInt(sc.nextLine())));
                        break;
                    case 4:
                        System.out.print("ID: ");
                        int uid = Integer.parseInt(sc.nextLine());
                        System.out.print("New marks: ");
                        manager.updateStudent(uid, Double.parseDouble(sc.nextLine()));
                        System.out.println("Updated.");
                        break;
                    case 5:
                        System.out.print("ID: ");
                        manager.deleteStudent(Integer.parseInt(sc.nextLine()));
                        System.out.println("Deleted.");
                        break;
                    case 6:
                        manager.saveToFile();
                        System.out.println("Saved. Bye!");
                        return;
                    default:
                        System.out.println("Invalid option.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            } catch (StudentNotFoundException | IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Something went wrong: " + e.getMessage());
            }
        }
    }
}
