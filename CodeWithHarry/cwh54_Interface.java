package CodeWithHarry;
interface Bicycle {
    int a = 18;
    void applyBrake(int decrement);
    void sppedUp(int increment);
}
interface HornBicycle{
    void blowHornK3g();
    void blowHornMhn();
}

class AvonCycle implements Bicycle, HornBicycle {
    void blowHorn() {
        System.out.println("poo poo pii pii");
    }

    public void applyBrake(int decrement) {
        System.out.println("Applying Brake");
    }

    public void sppedUp(int increment) {
        System.out.println("incresing speed");
    }
    public void blowHornK3g(){
        System.out.println("Horn Quality ");
    }
    public void blowHornMhn(){
        System.out.println("Horn Main Hoon na");
    }
}

public class cwh54_Interface {
    public static void main(String[] args) {
        AvonCycle cycleHarry = new AvonCycle();
        cycleHarry.applyBrake(1);
        //you can create properties in interfaces
        System.out.println(cycleHarry.a);
        //you cannot modify the properties in interfaces as they are final.
        // cycleHarry.a = 675;  --error

        cycleHarry.blowHornK3g();
        cycleHarry.blowHornMhn();

    }
}
