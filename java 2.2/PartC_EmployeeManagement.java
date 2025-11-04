import java.io.*;
import java.util.Scanner;

public class PartC_EmployeeManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("\n===== Employee Menu =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: addEmployee(sc); break;
                case 2: displayEmployees(); break;
                case 3: System.out.println("Goodbye!"); sc.close(); return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    public static void addEmployee(Scanner sc) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("employees.txt", true));
            System.out.print("Enter ID: ");
            String id = sc.nextLine();
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Designation: ");
            String des = sc.nextLine();
            System.out.print("Enter Salary: ");
            String salary = sc.nextLine();

            bw.write(id + "," + name + "," + des + "," + salary);
            bw.newLine();
            bw.close();

            System.out.println("Employee added!");
        } catch (Exception ex) { System.out.println(ex); }
    }

    public static void displayEmployees() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("employees.txt"));
            String line;
            System.out.println("\n----- Employees -----");
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                System.out.println("ID: " + data[0] + ", Name: " + data[1] + ", Post: " + data[2] + ", Salary: " + data[3]);
            }
            br.close();
        } catch (Exception ex) { System.out.println(ex); }
    }
}
