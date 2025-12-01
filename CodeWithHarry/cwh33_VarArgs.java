package CodeWithHarry;
public class cwh33_VarArgs {
    static int sum(int ...arr){
        int result = 0;
        for (int a:arr){
            result +=a;
        }
        return result;
    }
    public static void main(String[] args) {
        System.out.println("the sum of 2 , 4, 7 and 9 is:" + sum (2,4,7,9));
        System.out.println("sum of nothing is:" + sum());
    }
}
