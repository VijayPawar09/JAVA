package CodeWithHarry;

// import java.util.Scanner;
import java.util.*;

// public class Practice {
// public static void main(String[] args) {
// // int a =10;
// // if (a == 11){
// // System.out.println("i am 11");
// // }
// // else{
// // System.out.println("i am not 11");
// //}

// Scanner sc = new Scanner(System.in);

// System.out.println("Enter a first marks of subject:");
// byte m1 =sc.nextByte();
// System.out.println("Enter a second marks of subject:");
// byte m2 =sc.nextByte();
// System.out.println("Enter a third marks of subject:");
// byte m3 =sc.nextByte();

// float avg= (m1+m2+m3)/3.0f;

// if (avg >=40 && m1 >= 33 && m2 >=33 && m3 >= 33 ){
// System.out.println("Congratuulations!! you are passed");
// }
// else {
// System.out.println("Sorry You are not passed");
// }

// }
// }

// Online Java Compiler
// Use this editor to write, compile and run your Java code online

// class Math1 {
// int add (int a, int b){
// return a + b;
// }
// double add (double a, double b){
// return a + b;
// }
// }

// public class Practice {
// public static void main(String[] args) {
// Math1 obj = new Math1();
// System.out.println(obj.add(10, 20));
// System.out.println(obj.add(54.3, 9.1));
// }
// }

// class Vijay {
// void show(){
// System.out.println("Parent class");
// }
// }
// class Prerana extends Vijay{
// void show (){
// System.out.println("prerana extends the properties of the vijay");
// }
// }

// public class Practice {
// public static void main(String[] args) {
// Vijay obj = new Prerana();
// obj.show();

// }

// }

// Exception Handling:

// public class Practice {
// public static void main(String[] args) {
// try {
// int result = 10 / 2;
// System.out.println(result);
// } catch (ArithmeticException e) {
// System.out.println("Cannot divide by zero!");
// } finally {
// System.out.println("This always executes!");
// }
// }
// }

// Multithreading allows concurrent execution of class
// class MyThread extends Thread {
// public void run() {
// System.out.println("Thread Running...");
// }
// }

// public class Practice {
// public static void main(String[] args) {
// MyThread t1 = new MyThread();
// t1.start(); // Starts a new thread
// }
// }

// public class Practice{
// public static void main(String[] args) {
// String words = "One Two Three FOur FIve";
// int countWords = words.split("\\s").length;
// System.out.println(countWords);

// int[] Array1 = {23,45,65,99};
// int sum = 0;
// int i;

// for (i=0; i < Array1.length; i++){
// sum += Array1[i];
// }
// System.out.println(sum);

// String myStr = "Vijay";

// char[] myArray = myStr.toCharArray();

// System.out.println(myArray[1]);

// int[] Cars = {544,6596,3486,3236,22};

// Arrays.sort(Cars);
// for (int i : Cars){
// System.out.println(i);
// }

// int ages[] = {23,45,6,78,99,33,22,43,54};

// float avg, sum = 0;

// int length = ages.length;
// for (int age: ages){
// sum += age;
// }
// avg = sum /length;
// System.out.println(avg);

// }
// }

// class MathUtils{
// int add(int a, int b){
// return a + b;
// }
// int add (int a, int b, int c){
// return a + b + c;
// }
// double add (double a, double b){
// return a + b;
// }

// public static void main(String[] args) {
// MathUtils obj = new MathUtils();
// System.out.println(obj.add(20, 43));
// System.out.println(obj.add(22,34,65));
// System.out.println(obj.add(34.55, 65.4));
// }
// }

// class Animal{
// void makeSound(){
// System.out.println("Animal make sounds");
// }
// }
// class Dog extends Animal{
// void makeSound(){
// System.out.println("DOg barks");
// }
// }

// public class Test {
// public static void main(String[] args) {
// Animal myAnimal = new Animal();
// myAnimal.makeSound(); // Output: Animal makes a sound

// Animal myDog = new Dog(); // Polymorphism: Parent reference, Child object
// myDog.makeSound(); // Output: Dog barks (Overridden method is called)
// }
// }

// class Car {
// String model;
// int year;

// // Parameterized Constructor
// Car(String m, int y) {
// model = m;
// year = y;
// }

// void display() {
// System.out.println("Car Model: " + model + ", Year: " + year);
// }

// public static void main(String[] args) {
// Car myCar = new Car("Tesla", 2023);
// myCar.display();
// }
// }

// class Animal{
// void eat(){
// System.out.println("Animal can eat");
// }
// }
// class Dog extends Animal{
// void bark(){
// System.out.println("Dog bark");
// }
// }
// public class Practice{
// public static void main(String[] args) {
// Dog myDog = new Dog();
// myDog.eat();
// myDog.bark();
// }
// }

// Final variable:

// class Test{
// final int MAX_VALUE = 100;

// void display(){
// System.out.println("Max value:" + MAX_VALUE);
// }
// }

// public class Practice {
// public static void main(String[] args) {
// Test obj = new Test();
// obj.display();
// }
// }

// import java.io.*;

// public class Practice{
// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter a Number");
// int Number = sc.nextInt();

// System.out.println("Factorial of " + Number + " is:" +
// findFactorial(Number));

// if ( a % 2 == 0){

// System.out.println("This is Even Number");
// }
// else{
// System.out.println("This is Odd Number");
// }
// }
// public static int findFactorial(int num){
// if (num == 0 || num == 1){
// return 1;
// }
// else{
// return num * findFactorial(num -1);
// }
// }
// }

// import java.util.*;

// class MaximumProductsLimitException extends Exception {
//     public MaximumProductsLimitException(String message) {
//         super(message);
//     }
// }

// class weightLimitException extends Exception{
//     public weightLimitException(String message){
//         super(message);
//     }
// }

// class ShoppingCart {
// private static final int MAX_PRODUCT = 5;

// public void addToCart(int quantity) throws MaximumProductsLimitException {
// if (quantity > MAX_PRODUCT) {
// throw new MaximumProductsLimitException("cannot add more than 5");
// }
// System.err.println("products add to cart");
// }
// }

// class TabletWeight{
// private static final double MAX_WEIGHT = 500.0;
// private double weight;

// public TabletWeight( double weight) throws weightLimitException{
// if (weight > MAX_WEIGHT){
// throw new weightLimitException("max weigth is 500.0 mg ");
// } this.weight = weight;
// }
// public double getWeight() {
// return weight;
// }
// }

// public class Practice{
// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);
// System.out.println("Enter the weight of tablet");
// double weight = sc.nextDouble();

// }
// }
// public class Practice {
// public static void main(String[] args) {
// ShoppingCart cart = new ShoppingCart();
// try {
// cart.addToCart(3);
// cart.addToCart(9);
// } catch (MaximumProductsLimitException e) {
// System.out.println("Exception :" + e.getMessage());
// }
// }
// }

import java.util.*;

public class Practice {
    public static void main(String[] args) {
        Vector<Integer> scores = new Vector<>();
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number of participants");
        int n = sc.nextInt();

        if (n < 3) {
            System.out.println("Enter at least 3");
            return;
        }
        System.out.println("At least 3 reuired:");
        for (int i = 0; i < n; i++) {
            System.out.println("score of participants: " + (i + 1));
            scores.add(sc.nextInt());
        }

        int first = Collections.max(scores);
        scores.remove(Integer.valueOf(first));

        int second = Collections.max(scores);
        scores.remove(Integer.valueOf(second));

        int third = Collections.max(scores);
        scores.remove(Integer.valueOf(third));

        System.out.println("Winners:");
        System.out.println(first);
        System.out.println(second);
        System.out.println(third);
    }
}