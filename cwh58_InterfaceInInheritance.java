package CodeWithHarry;
interface sampleInterface{
    void meth1();
    void meth2();
}
interface childSampleInterface extends sampleInterface {
    void meth3();
    void meth4();
}
class MySampleClass implements childSampleInterface {
    public void meth1(){
        System.out.println("Meth1");
    }
    public void meth2(){
        System.out.println("Meth2");
    }
    public void meth3(){
        System.out.println("Meth3");
    }
    public void meth4(){
        System.out.println("Meth4");
    }
}

public class cwh58_InterfaceInInheritance {
    public static void main(String[] args) {
        MySampleClass obj = new MySampleClass();
        obj.meth1();
        obj.meth2();
        obj.meth3();
        obj.meth4();
    }
}


/// in this above code they can use of interface in the inheritance 
/// in the sample interface they can create two method 
/// and in the child class they can inherit the properties of the parent class 
/// if in the MySampleClass they can not take the property in meth1, meth2 , meth3, meth4 they can give us error 
/// because make a class abstarct or take all the properties 