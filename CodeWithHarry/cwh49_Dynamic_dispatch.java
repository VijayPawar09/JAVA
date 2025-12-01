package CodeWithHarry;
class Phone{
    public void showTime(){
        System.out.println("Time is 8 am");
    }
    public void on(){
        System.out.println("Turning on Phone");
    }
}
class SmartPhone extends Phone {
    public void music(){
        System.out.println("Music Playing");
    }
    public void on(){
        System.out.println("Turning on SmartPhone");
    }
}

public class cwh49_Dynamic_dispatch {
    public static void main(String[] args) {
        Phone obj = new SmartPhone();  //Allowed
        // SmartPhone obj2 = new Phone(); //not allowed

        obj.showTime();
        obj.on();
        // obj.music(); //Not allowed
    }
}
