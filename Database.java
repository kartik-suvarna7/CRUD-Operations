import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.*;
import com.mysql.jdbc.Driver;
import java.util.Scanner;

public class Database {
        static Scanner sc = new Scanner(System.in);
        private static String url = "jdbc:mysql://localhost:3306/student_db";
        private static String username = "java_user";
        private static String password = "StrongPassword123!";
    public static void main(String[] args) {
        displayStudent();
    }


            public static void addStudent () {
                String query = "INSERT INTO students" + "(Student_Id,First_Name,Last_Name,Age,Course,Email)" + " VALUES(?,?,?,?,?,?)";
                try (
                        Connection conn = DriverManager.getConnection(url, username, password);
                        PreparedStatement ps = conn.prepareStatement(query)) {
                    System.out.println("Enter Student Id:");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter First Name:");
                    String first = sc.nextLine();
                    System.out.println("Enter Last Name:");
                    String last = sc.nextLine();
                    System.out.println("Enter Age:");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter Course:");
                    String course = sc.nextLine();
                    System.out.println("Email:");
                    String Email = sc.nextLine();

                    ps.setInt(1, id);
                    ps.setString(2, first);
                    ps.setString(3, last);
                    ps.setInt(4, age);
                    ps.setString(5, course);
                    ps.setString(6, Email);

                    int rows =ps.executeUpdate();

                    System.out.println("Student record added successfully");
                }catch(SQLException e){
                    System.out.println("Error:" + e.getMessage());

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
                System.out.println("Error:" + e.getMessage());
            }

        }
        public static void searchStudent(){
            System.out.println("Enter Student Id:");
            int id= sc.nextInt();
        String query="SELECT * FROM students WHERE student_id=?";
        try( Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1,id);
            ResultSet rs1=ps.executeQuery();
            if(rs1.next()){
                System.out.println("First_Name:"+rs1.getString("First_Name"));
                System.out.println("Last_Name:"+rs1.getString("Last_Name"));
                System.out.println("Student Found");
            }else{
                System.out.println("Student not found!");
            }
        }catch(SQLException e){
            System.out.println("Error:" + e.getMessage());
        }
        }
        public static void updateStudentEmail() {
            System.out.println("Enter student id:");
            int id=sc.nextInt();
            sc.nextLine();
            System.out.println("Enter new email:");
            String email= sc.nextLine();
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
                System.out.println("Error:" + e.getMessage());
            }
        }
    public static void deleteStudent(){
        System.out.println("Enter Student Id:");
        int id = sc.nextInt();
        sc.nextLine();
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
            System.out.println("Error:" + e.getMessage());
        }
    }
    public static void findStudent(){
        System.out.println("Enter Student Id:");
        int id = sc.nextInt();
        sc.nextLine();
        String query="SELECT * FROM students WHERE Student_ID=?";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1,id);
            ResultSet rs2=ps.executeQuery();


                if (rs2.next()) {
                    System.out.println("Student found");
                    System.out.println("Student_Id:" + rs2.getInt("Student_Id"));
                    System.out.println("First_Name:" + rs2.getString("First_Name"));
                    System.out.println("Last_Name:" + rs2.getString("Last_Name"));
                    System.out.println("Age:" + rs2.getInt("Age"));
                    System.out.println("Course:" + rs2.getString("Course"));
                    System.out.println("Email:" + rs2.getString("Email"));
                } else {
                    System.out.println("Student not found");
                }

        } catch (SQLException e) {
            System.out.println("Error:" + e.getMessage());
        }
    }
}










    

