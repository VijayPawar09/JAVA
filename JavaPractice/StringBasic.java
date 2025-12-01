package JavaPractice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collector;
import java.util.stream.Collectors;

//     class Students implements Cloneable {
//     int id;
//     String name;

//     public Students(int id, String name){
//         this.id = id;
//         this.name = name;
//     }

//     public Object clone() throws CloneNotSupportedException{
//         return super.clone();
//     }
// }
// public class StringBasic {
//     public static void main(String[] args) {

//         Students original = new Students(101, "Vijay");

//         Students Cloned = (Students) original.clone();

//         System.out.println("Original: " + original.id + " , " + original.name);

//         System.out.println("Cloned : " + Cloned.id + " " + Cloned.name);

//         Cloned.id = 102;
//         System.out.println("After the change:" + original.id);
//         System.out.println("After the change:" + Cloned.id);
//     }catch(CloneNotSupportedException){
//         e.printstackTarceTrees;
//     }
// }
// String str1 = "Hello"; 
// String str2 = "World";

// System.out.println(str1.substring(0, 2));

// System.out.println(str1.concat(str2));

// System.out.println(str2.length());

// StringBuilder sb = new StringBuilder("Initial");

// sb.append(str2);

// sb.insert(8, "new");

// sb.reverse();

// System.out.println("String Builder" +  sb.toString());

// double x = -10.25;
// double y = 2.5;

// System.out.println(Math.abs(x));
// System.out.println(Math.sqrt(y));
// System.out.println(Math.pow(x, y));
// System.out.println(Math.pow(x, y));

// LocalDate date = LocalDate.now();
// LocalTime time = LocalTime.now();
// LocalDateTime dateTime = LocalDateTime.now();

// System.out.println("CurrentTime:" + time);
// System.out.println("Date:" + date);
// System.out.println(dateTime);

// DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy HH:mm:ss");
// String formattedDateTime = dateTime.format(formatter); 

// System.out.println("Formatted Date-Time: " + formattedDateTime); // e.g., 06 October 2025 18:01:19

// LocalDate nextWeek = date.plusWeeks(1); // date is unchanged
// System.out.println("Date next week: " + nextWeek);

public class StringBasic {
        // public static void main(String[] args) {
                // List<String> list = new ArrayList<>();
                // list.add("Apple");
                // list.add("Blueberry");
                // list.add("Guava");

                // System.out.println("get elemenet from list:" + list.get(1));

                // List<String> alist = new LinkedList<>();
                // alist.add("start");
                // alist.add(1, "Middle");
                // alist.add(2, "end");

                // System.out.println("LinkedList: " + alist);

                // Set<String> set = new HashSet<>();
                // set.add("Vijay");
                // set.add("Kishor");
                // set.add("Atari");
                // set.add("Neha");
                // set.add("Vijay");

                // System.out.println("Hashset: they do not main insertion order and cannot
                // contain duplicates:" + set);

                // Set<Integer> Aset = new TreeSet<>();
                // Aset.add(21);
                // Aset.add(90);
                // Aset.add(43);
                // Aset.add(00);

                // System.out.println("TreeSet maintaines insertion order and contain
                // duplicates: " + Aset);

                // Map<Integer, String> map = new HashMap<>();
                // map.put(1, "Vijay");
                // map.put(10, "Ajay");
                // map.put(3, "Ritesh");
                // map.put(2, "Rushi");

                // System.out.println("HashMap maintaines insertion order :" + map);

                // Map<Integer, String> lmap = new LinkedHashMap<>();
                // lmap.put(2, "Solanki");
                // lmap.put(4, "Gupta");
                // lmap.put(1, "Jk");

                // System.out.println("LinkedHasMap does not maintain inserion order " + lmap);

                // Queue<Integer> q = new PriorityQueue<>();
                // q.offer(30);
                // q.offer(20);
                // q.offer(50);
                // System.out.println("Priority Queue:" + q); // smallest number first

                // ArrayDeque<String> stack = new ArrayDeque<>();
                // stack.push("A");
                // stack.push("C");
                // stack.push("B");
                // stack.pop();
                // System.out.println("ArrayDeque using stack :" + stack);

                // List<String> fruits = new ArrayList<>(List.of("Mango", "Banana", "Apple",
                // "Orange"));
                // Iterator<String> it = fruits.iterator();

                // while(it.hasNext()){
                // String fruit = it.next();
                // if(fruit.equals("Apple")){
                // it.remove();
                // }
                // }
                // System.out.println("List after iterator removeal:" + fruits);


        // Runnable R1 = new Runnable() {
        //         public void run(){
        //                 System.out.println("We are learning Lambada function : Lambda function is a anonymous function without a name it is help to write code in concise way.");
        //         }
        // };

        // Runnable R2 = () -> System.out.println("Runnable lambda Expression.");
       
        // new Thread(R1).start();
        // new Thread(R2).start();

        //Functional Interface : 
        // @FunctionalInterface
        // interface Calculator { 
        //         int operate(int a, int b);

        //         default void printOperation(){
        //                 System.out.println("Performing Calculation:");
        //         }
        // }

        // // public class FunctionalInterfaceExample(){
        //         public static void main(String[] args){
        //                 Calculator addition = (x,y) -> x + y;
        //                 Calculator Multi = (x,y) -> x * y;

        //                 System.out.println("Addition :" + addition);
        //                 System.out.println("Multiplication: " + Multi);
        //         }
        // }


        public static void main(String[] args) {
        // List<String> names = Arrays.asList("Vijay", "Kishor", "Niharika", "Ritesh", "Rushikesh");

        // List<String> filtereAndMapped = names.stream()
        //     .filter(name -> name.startsWith("R"))
        //     .map(String :: toUpperCase)
        //     .collect(Collectors.toList());

        // System.out.println("Filtered and Mapped:" + filtereAndMapped);

        // List<Integer> numbers = Arrays.asList(1,2,3,4,5);

        // int sumSquaresOfEven = numbers.stream()
        //    .filter(n -> n % 2 == 0)
        //    .map(n -> n * n)
        //    .reduce(0, Integer :: sum);

        //    System.out.println("Sum square of even numbers: " + sumSquaresOfEven);

        //    numbers.forEach(n -> System.out.println(n + " "));
        //    System.out.println();



        // LocalDate date = LocalDate.now();
        // LocalTime time = LocalTime.of(15, 30, 45);

        // LocalDateTime dateTime = LocalDateTime.of(date, time);

        // System.out.println(date);
        // System.out.println(time);
        // System.out.println(dateTime);

        // LocalDate tomorrow = date.plusDays(1);
        // System.out.println("Tommorw date :" + tomorrow);


        // String userInput = "admin";

        // String sql = "select * from employee where name = ? and salary = 20 LPA";

        // try (PreparedStatement ps = conn.preparedStatement(sql)){
        //         ps.setString(1, userInput);
        //         ps.setInt(2, 29);

        //       try(ResultSet rs = rs.executeQuery())  {
        //         while(rs.next()){
        //                 System.out.println("Employee Found:" + rs.getString("name"));
        //         }
        //       }
        // }catch(SQLException){
        //         e.printstackTarce();
        // }


        import java.sql.*;

// public class JDBCCRUDBasics {

//     // Database connection details
//     private static final String DB_URL = "jdbc:mysql://localhost:3306/testdb";
//     private static final String USER = "your_user";
//     private static final String PASS = "your_password";

//     public static void main(String[] args) {
//         // Step 1: Load the driver (often automatic now)
//         try {
//             Class.forName("com.mysql.cj.jdbc.Driver");
//         } catch (ClassNotFoundException e) {
//             System.err.println("JDBC Driver not found.");
//             e.printStackTrace();
//             return;
//         }

//         // Step 2-6: Operations using try-with-resources for automatic closing
//         try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) {
//             // C - Create (Insert)
//             createRecord(conn, "Alice", 101, 55000.00);

//             // R - Read (Select)
//             readRecords(conn);

//             // U - Update
//             updateRecord(conn, 101, 60000.00);

//             // R - Read again to confirm update
//             System.out.println("\n--- After Update ---");
//             readRecords(conn);
            
//             // D - Delete
//             deleteRecord(conn, 101);

//             // R - Read one last time
//             System.out.println("\n--- After Delete ---");
//             readRecords(conn);

//         } catch (SQLException e) {
//             e.printStackTrace();
//         }
//     }

//     // CREATE (INSERT)
//     private static void createRecord(Connection conn, String name, int id, double salary) throws SQLException {
//         String sql = "INSERT INTO Employees (employee_id, name, salary) VALUES (?, ?, ?)";
//         try (PreparedStatement ps = conn.prepareStatement(sql)) {
//             ps.setInt(1, id);
//             ps.setString(2, name);
//             ps.setDouble(3, salary);
//             int rowsAffected = ps.executeUpdate();
//             System.out.println(rowsAffected + " record(s) created.");
//         }
//     }

//     // READ (SELECT)
//     private static void readRecords(Connection conn) throws SQLException {
//         String sql = "SELECT employee_id, name, salary FROM Employees";
//         try (Statement stmt = conn.createStatement();
//              ResultSet rs = stmt.executeQuery(sql)) {
            
//             while (rs.next()) {
//                 int id = rs.getInt("employee_id");
//                 String name = rs.getString("name");
//                 double salary = rs.getDouble("salary");
//                 System.out.printf("ID: %d, Name: %s, Salary: %.2f%n", id, name, salary);
//             }
//         }
//     }

//     // UPDATE
//     private static void updateRecord(Connection conn, int id, double newSalary) throws SQLException {
//         String sql = "UPDATE Employees SET salary = ? WHERE employee_id = ?";
//         try (PreparedStatement ps = conn.prepareStatement(sql)) {
//             ps.setDouble(1, newSalary);
//             ps.setInt(2, id);
//             int rowsAffected = ps.executeUpdate();
//             System.out.println(rowsAffected + " record(s) updated.");
//         }
//     }

//     // DELETE
//     private static void deleteRecord(Connection conn, int id) throws SQLException {
//         String sql = "DELETE FROM Employees WHERE employee_id = ?";
//         try (PreparedStatement ps = conn.prepareStatement(sql)) {
//             ps.setInt(1, id);
//             int rowsAffected = ps.executeUpdate();
//             System.out.println(rowsAffected + " record(s) deleted.");
//         }
//     }
}
        }
}