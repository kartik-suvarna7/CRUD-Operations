import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.*;
import java.util.Scanner;

public class Database {
    static Scanner sc = new Scanner(System.in);
    private static String url = "jdbc:mysql://localhost:3306/student_db";
    private static String username = "java_user";
    private static String password = "StrongPassword123!";
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            displayMenu();
        }
    }
    public static void displayMenu() {
        int choice = 0;
        while (choice != 6) {
            System.out.println("\n====Student Management System====");
            System.out.println("1.Add student");
            System.out.println("2.Display all students");
            System.out.println("3.Search student by Id");
            System.out.println("4.Update student email");
            System.out.println("5.Delete student");
            System.out.println("6.Exit");

            System.out.println("Enter your choice:");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    displayStudent();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    updateStudentEmail();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    System.out.println("Exiting Student Management System.");
                    break;
                default:
                    System.out.println("Invalid choice.Please try again.");
                    break;
            }
        }
    }
            public static void addStudent () {
                String query = "INSERT INTO students" + "(Student_Id,First_Name,Last_Name,Age,Course,Email)" + " VALUES(?,?,?,?,?,?)";
                try (
                        Connection conn = DriverManager.getConnection(url, username, password);
                        PreparedStatement ps = conn.prepareStatement(query)) {
                    System.out.println("Enter Student Id:");
                    int id = getValidId();
                    String first = getValidName("Enter First Name:");
                    String last = getValidName("Enter Last Name:");
                    System.out.println("Enter Age:");
                    int age = getValidAge();
                    String course = getValidName("Enter Course");
                    System.out.println("Email:");
                    String Email = getValidEmail();

                    ps.setInt(1, id);
                    ps.setString(2, first);
                    ps.setString(3, last);
                    ps.setInt(4, age);
                    ps.setString(5, course);
                    ps.setString(6, Email);

                    int rows =ps.executeUpdate();

                    System.out.println("Student record added successfully");
                }catch(SQLException e){
                    handleSqlException("adding student",e);
                }
            }
        public static void displayStudent () {
        String query="SELECT * FROM students";
            try (
                    Connection conn = DriverManager.getConnection(url,username,password);
                    Statement stmt = conn.createStatement();
                    ResultSet rs = stmt.executeQuery(query);
            ) {
                while(rs.next()){
                    int id = rs.getInt("Student_Id");
                    String first=rs.getString("First_Name");
                    String last=rs.getString("Last_Name");
                    int age = rs.getInt("Age");
                    String course=rs.getString("Course");
                    String email=rs.getString("Email");

                    System.out.println("Id:"+id+",First_Name:"+first+",Last_Name:"+last+",Age:"+age+",Course:"+course+",Email:"+email);
                }
            }catch(SQLException e){
                handleSqlException("retrieving students", e);
            }

        }
        public static void searchStudent(){
            System.out.println("Enter Student Id:");
            int id= getValidId();
        String query="SELECT * FROM students WHERE student_id=?";
        try( Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1,id);
            ResultSet rs1=ps.executeQuery();
            if(rs1.next()){
                System.out.println("Student_Id:" + rs1.getInt("Student_Id"));
                System.out.println("First_Name:" + rs1.getString("First_Name"));
                System.out.println("Last_Name:" + rs1.getString("Last_Name"));
                System.out.println("Age:" + rs1.getInt("Age"));
                System.out.println("Course:" + rs1.getString("Course"));
                System.out.println("Email:" + rs1.getString("Email"));
                System.out.println("Student Found");
            }else{
                System.out.println("Student not found!");
            }
        }catch(SQLException e){
            handleSqlException("searching student by ID", e);
        }
        }
        public static void updateStudentEmail() {
            System.out.println("Enter student id:");
            int id=getValidId();
            System.out.println("Enter new email:");
            String email= getValidEmail();
            String query = "UPDATE students SET email=? WHERE Student_Id=?";
            try (Connection conn = DriverManager.getConnection(url, username, password);
                 PreparedStatement ps = conn.prepareStatement(query)) {
                ps.setString(1,email);
                ps.setInt(2, id);
                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Email updated successfully");
                } else {
                    System.out.println("Student id not found");
                }
            } catch (SQLException e) {
                handleSqlException("updating student email",e);
            }
        }
    public static void deleteStudent(){
        System.out.println("Enter Student Id:");
        int id = getValidId();

        String query="DELETE FROM students WHERE Student_ID=?";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1,id);
            int rows= ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student record deleted Successfully");
            } else {
                System.out.println("Student record not found");
            }
        } catch (SQLException e) {
            handleSqlException("deleting student",e);
        }
    }
    private static int getValidId(){
        while(true) {
            int id=0;
            if (sc.hasNextInt()) {
                id = sc.nextInt();
                sc.nextLine();
                if(id>0){
                    return id;
                }else{
                    System.out.println("Id must be positive number.");
                }
            }else{
                System.out.println("Invalid input.Please enter numbers only.");
                sc.next();
            }
        }
    }
    private static int getValidAge(){
        while(true) {
            int age=0;
            if (sc.hasNextInt()) {
                age = sc.nextInt();
                sc.nextLine();
                if(age>=1 && age<=100){
                    return age;
                }else{
                    System.out.println("Invalid Age.");
                }
            }else{
                System.out.println("Invalid input.Please enter numbers only.");
                sc.next();
            }
        }
    }

    public static String getValidName(String message){
        while (true){
            System.out.println(message);
            String input =sc.nextLine().trim();
            if(input.isEmpty()){
                System.out.println("This field cannot be empty.Please enter a input.");
            }else if  (!input.matches("^[A-Za-z]+$")){
                System.out.println("Invalid input.Please enter letters only.");
            }else{
                System.out.println("Valid name:"+ input);
                return input;
            }
        }
    }
    private static String getValidEmail(){
        while(true) {
            String email = sc.nextLine();
            if(email.matches("[A-Za-z0-9._-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}")){
                return email;
            }else{
                System.out.println("Invalid email.Please enter valid email address.");
            }
        }
    }
    private static void handleSqlException(String action, SQLException e) {
        if (e.getErrorCode() == 1062) {
            System.out.println("Error while " + action + ": A student with that ID or email already exists.");
        } else {
            System.out.println("Database error while " + action + ": " + e.getMessage());
        }
    }
}