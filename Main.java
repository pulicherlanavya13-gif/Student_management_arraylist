import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO dao = new StudentDAO();
        ArrayList<Student> studentList = dao.getAllStudents();

        int choice;

        do {

            System.out.println("\n===== STUDENT MANAGEMENT USING ARRAYLIST =====");
            System.out.println("1. Display All Students");
            System.out.println("2. Search Student by ID");
            System.out.println("3. Display Students by Department");
            System.out.println("4. Update Student Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Display Total Students");
            System.out.println("7. Add Student");
            System.out.println("8. Reload Students from Database");
            System.out.println("9. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    
                    if (studentList.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        System.out.println("\n--- Student Details ---");

                        for (Student s : studentList) {
                            s.displayDetails();
                        }
                    }
                    break;

                case 2:
                   
                    System.out.print("Enter Student ID: ");
                    int searchId = sc.nextInt();

                    boolean found = false;

                    for (Student s : studentList) {

                        if (s.getStudentId() == searchId) {
                            s.displayDetails();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student Not Found.");
                    }
                    break;

                case 3:
                    
                    sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    boolean deptFound = false;

                    for (Student s : studentList) {

                        if (s.getDepartment().equalsIgnoreCase(dept)) {
                            s.displayDetails();
                            deptFound = true;
                        }
                    }

                    if (!deptFound) {
                        System.out.println("No students in this department.");
                    }
                    break;

                case 4:
                    
                    System.out.print("Enter Student ID: ");
                    int updateId = sc.nextInt();

                    Student updateStudent = null;

                    for (Student s : studentList) {

                        if (s.getStudentId() == updateId) {
                            updateStudent = s;
                            break;
                        }
                    }

                    if (updateStudent != null) {

                        System.out.println("Existing Marks: "
                                + updateStudent.getMarks());

                        System.out.print("Enter New Marks: ");
                        double newMarks = sc.nextDouble();

                        if (dao.updateMarks(updateId, newMarks)) {

                        
                            updateStudent.setMarks(newMarks);

                            System.out.println("Marks Updated Successfully.");
                        } else {
                            System.out.println("Database Update Failed.");
                        }

                    } else {
                        System.out.println("Student Not Found.");
                    }
                    break;

                case 5:
                    
                    System.out.print("Enter Student ID to Delete: ");
                    int deleteId = sc.nextInt();

                    Student deleteStudent = null;

                    for (Student s : studentList) {

                        if (s.getStudentId() == deleteId) {
                            deleteStudent = s;
                            break;
                        }
                    }

                    if (deleteStudent != null) {

                        
                        if (dao.deleteStudent(deleteId)) {

                            // Remove object from ArrayList
                            studentList.remove(deleteStudent);

                            System.out.println("Student Deleted Successfully.");
                        } else {
                            System.out.println("Database Delete Failed.");
                        }

                    } else {
                        System.out.println("Student Not Found.");
                    }
                    break;

                case 6:
                    
                    System.out.println("Total Students: "
                            + studentList.size());
                    break;

                case 7:
                  
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    Student newStudent = new Student(
                            id, name, department, age, marks);

                    if (dao.insertStudent(newStudent)) {

                        studentList.add(newStudent);

                        System.out.println("Student Added Successfully.");
                    } else {
                        System.out.println("Student Insert Failed.");
                    }
                    break;

                case 8:
                    studentList = dao.getAllStudents();

                    System.out.println("Student List Reloaded.");
                    break;

                case 9:
                    System.out.println("Exiting Program...");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 9);

        sc.close();
    }
}
