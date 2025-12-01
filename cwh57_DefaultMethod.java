package CodeWithHarry;
interface MyCamera {
    void takeSnap();
    void recordVideo();
    private void greet(){
        System.out.println("Good Morning");
    }
    default void record4KVideo(){
        greet();
        System.out.println("Recording in 4k...");
    }
}

interface Mywifi {
    String[] getNetworks();
    void connectToNetworks(String network);
}

class MyCellPhone {
    void callNumber(int phoneNumber) {
        System.out.println("Calling" + phoneNumber);
    }

    void pickCall() {
        System.out.println("Connecting...");
    }

}

class MySmartPhone extends MyCellPhone implements Mywifi, MyCamera {

   public void takeSnap() {
        System.out.println("Taking Snap");
    }
    
    public void recordVideo(){
        System.out.println("Taking Video");
    }

    public String[] getNetworks(){
        System.out.println("Getting list of networks");
        String[] networkList = {"Harry", "Prashanth", "Anjali"};
        return networkList;
    }
    public void connectToNetworks(String network){
        System.out.println("Connecting to " + network);
    }
}

public class cwh57_DefaultMethod {
    public static void main(String[] args) {
        MySmartPhone ms = new MySmartPhone();
        ms.record4KVideo();

        String[] ar = ms.getNetworks();
        for (String item: ar){
            System.out.println(item);
        }
    }
}
