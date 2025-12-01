package CodeWithHarry;
abstract class Base {
    public Base() {
        System.out.println("I am a constructor of Base Class");
    }

    public void sayHello() {
        System.out.println("Hello");
    }

    abstract public void greet();
}

class Child extends Base {
    @Override
    public void greet() {
        System.out.println("Good morning");
    }
}

public class cwh53_Abstract {
    public static void main(String[] args) {
        
    }

}
