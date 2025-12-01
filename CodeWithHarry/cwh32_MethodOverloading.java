package CodeWithHarry;
public class cwh32_MethodOverloading {
    // Method to change an integer value
    static void change(int a) {
        a = 98; // This won't affect the original variable
    }

    // Method to change an array
    static void change2(int[] arr) {
        arr[0] = 98; // This will modify the original array
    }

    static void foo(){
        System.out.println("Good morning Bro!");
    }

    static void foo(int a, int b){
        System.out.println("Good morning " + a + " bro!");
        System.out.println("Good morning" + b + " bro");
    }

    public static void main(String[] args) {
        // Case 1: Changing the integer
        int x = 67;
        change(x); // Passing by value
        System.out.println("The value of x after running change is: " + x);

        // Case 2: Changing the array
        int[] marks = {34, 76, 88, 76, 87, 66};
        change2(marks); // Passing by reference
        System.out.println("The value of marks[0] after running change2 is: " + marks[0]);

        foo();
        foo(3000, 1000);
    }
}
