package CodeWithHarry;
class C1{
    public int a = 89;
    private int b = 32;
    protected int c = 97;
    int d = 21;

    public void meth(){
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
    }
}

public class cwh66_access_modifiers {
    public static void main(String[] args) {
        C1 c = new C1();

        System.out.println(c.a);
        // System.out.println(c.b);
        System.out.println(c.c);
        System.out.println(c.d);
    }
   
}
