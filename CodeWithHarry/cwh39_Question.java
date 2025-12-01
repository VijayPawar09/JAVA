package CodeWithHarry;


class Employee{
    int salary;
    String name;

    public int getSalary(){
        return salary;
    }
    public String getName(){
        return name;
    }
    public  void setName(String n){
        name = n;
    }
}
class Cellphone {
    public void Ring (){
        System.out.println("Ringing...");
    }
    public void call (){
        System.out.println("Calling..");
    }
    public void callFriend (){
        System.out.println("Calling to friends..");
    }
}
class Square {
    int side;
    public int area (){
        return side*side;
    }
    public int perimeter(){
        return 4*side;
    }
}
class Tommy {
    public void Eat(){
        System.out.println("Eating the meat");
    }
    public void run(){
        System.out.println("Running from the enemy");
    }
}

public class cwh39_Question {
    public static void main(String[] args) {
        //problem 1:
        // Employee harry = new Employee();
        // harry.setName("CodeWithHarry");
        // System.out.println(harry.getName());

        // harry.salary = 347;
        // System.out.println(harry.getSalary());


        //problem 2:
        // Cellphone asus = new Cellphone();
        // asus.callFriend();
        // asus.Ring();
        // asus.call();

        //problem 3
        // Square sq = new Square();
        // sq.side = 3;
        // System.out.println(sq.area());
        // System.out.println(sq.perimeter());

        //problem 5
        Tommy One = new Tommy();
        One.run();
        One.Eat();
    }
}
