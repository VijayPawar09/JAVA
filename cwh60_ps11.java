package CodeWithHarry;
abstract class Pen{
    abstract void write();
    abstract void refill();
}
class FountainPen extends Pen{
    void write(){
        System.out.println("Write");
    }
    void refill(){
        System.out.println("refill");
    }
    void changeNib(){
        System.out.println("Change Nib");
    }
}

class Monkey {
    void jump(){
        System.out.println("Jump");
    }
    void bite(){
        System.out.println("Bite");
    }
}
interface BasicAnimal{
    void eat();
    void sleep();

}
class Human extends Monkey implements BasicAnimal{
    void speak()   {
        System.out.println("Hello Sir!");
    }
    public void sleep(){
        System.out.println("Sleeping");
    }
    public void eat(){
        System.out.println("Eating");
    }
}

abstract class Telephone{
    abstract void ring();
    abstract void lift();
    abstract void disconnect();
}

class SmartTelephone extends Telephone{
    void ring(){
        System.out.println("ring");
    }
    void lift(){
        System.out.println("lift");
    }
    void disconnect(){
        System.out.println("disconnect");
    }
    void call(){
        System.out.println("call");
    }
}

interface TvRemote {
    void powerOn();
    void powerOff();
}

interface SmartTvRemote extends TvRemote{
    void openApp(String appName);
    void connectToWifi(String networkName);
}

class SmartTv implements SmartTvRemote{
    public void powerOn(){
        System.out.println("power on");
    }

    public void powerOff(){
        System.out.println("power off ");
    }
    public void openApp(String appName){
        System.out.println("Opening app:" + appName);
    }

    public void connectToWifi(String networkName){
        System.out.println("Connecting to WiFI" + networkName);
    }
}
public class cwh60_ps11 {
    public static void main(String[] args) {
        //Q1 & Q2
        // FountainPen F = new FountainPen();
        //  F.refill();

        //Q3
         Human harry = new Human();
         harry.eat();
         harry.jump();

         //Q5
         Monkey m = new Human();
        //m.speak()  ---> Cannot use speak method because the reference is monkey which does not have speak method
        m.jump();
        m.bite();

        BasicAnimal B = new Human();
        B.eat();
        B.sleep();
        // B.speak(); -->Cannot use speak method because the reference is BasicAnimal which does not have speak method

        //Q4
        Telephone T = new SmartTelephone();
        T.ring();
        // T.call(); --> Cannot use call method because the reference is Telephone which does not have call method

        //Q6
        SmartTv myTv = new SmartTv();
        myTv.powerOff();
        myTv.powerOn();
        myTv.openApp("youtube");
        myTv.connectToWifi("homenetwork");



    }    
}
