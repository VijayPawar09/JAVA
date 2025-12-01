package CodeWithHarry;
class Employee {
    int id;
    String name;
    int salary;

    public void printDetails() {
        System.out.println("My id is: " + id);
        System.out.println("and my name is: " + name);
    }
    public int getSalary(){
        return salary;
    }
}

public class cwh38_CustomClass {
    public static void main(String[] args) {
        System.out.println("This is our custom class");

        Employee harry = new Employee();
        Employee john = new Employee();

        harry.id = 1;
        harry.name = "Harry";
        john.id = 2;
        john.name = "John";
        john.salary = 12000;

        // Print the details of each employee
        harry.printDetails();
        john.printDetails();
        int salary = john.getSalary();
        System.out.println(salary);
    }
}
