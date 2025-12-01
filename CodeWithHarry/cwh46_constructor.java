package CodeWithHarry;
class Base{
    Base(){
        System.out.println("I am a constructor");
    }
    Base(int x){
        System.out.println("I am a overloaded constructor with value of x is:" + x);
    }

    // public int x;

    // public int getX(){
    //     return x;
    // }
    // public void setX(int x){
    //     this.x = x;
    // }
}
class Derived extends Base{
    // public int y;

    // public int getY(){
    //     return y;
    // }
    // public void setY(int y){
    //     this.y = y;
    // }

    Derived(){
        // super(a:0);
        System.out.println("I am a derived class constructor");
    }
    Derived(int x, int y){
        super(x);
        System.out.println("I am an overloaded constructor of derived with value of y is:" + y);
    }
}

class childOfDerived extends Derived{
    childOfDerived(){
        System.out.println("I am child of derived constructor");
    }
    childOfDerived(int x, int y, int z){
        super(x, y);
            System.out.println("I am an overloaded constructor of derived with value of y is:" + z);

    }
}

public class cwh46_constructor {
    public static void main(String[] args) {
        // Base b = new Base();
        // Derived d = new Derived(14, 9);

        childOfDerived cd = new childOfDerived(22, 12, 10);
        
    }
}
