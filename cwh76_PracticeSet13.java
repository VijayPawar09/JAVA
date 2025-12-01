package CodeWithHarry;
class Practice13 extends Thread {
    public void run() {
        System.out.println("Good Morning");
    }
}

class Practice13B extends Thread {
    public void run() {
        while (true) {
            try {
                Thread.sleep(200);
            } catch (Exception e) {
                System.out.println(e);
            }
            System.out.println("WelCome");
        }
    }
}

public class cwh76_PracticeSet13 {
    public static void main(String[] args) {
        Practice13 p1 = new Practice13();
        Practice13B p2 = new Practice13B();
        // p1.setPriority(6);
        // p2.setPriority(9);
        System.out.println(p1.getPriority());
        System.out.println(p2.getPriority());
        System.out.println(p2.getState());
        // p1.start();
        // p2.start();
    }
}
