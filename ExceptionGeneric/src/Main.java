//public class Main {
//    public static void fun(int a, int b)throws ArithmeticException{
//        int c;
//        try{
//            c=a/b;
//        }catch (ArithmeticException e){
//            System.out.println("Exception "+e);
//        }
//    }
//    public static void main(String[] args) {
//
//        int a=5;
//        fun(a,0);
//    }
//}

//class Exceptionthrow{
//    static void fun(int a,int b){
//        int c;
//        if(b==0) {
//            throw new ArithmeticException("divide by zero !!!");
//        }
//        else {
//            c=a/b;
//        }
//    }
//    public static void main(String[]args){
//        int a=5;
//        int b=0;
//        fun(a,b);
//    }
//
//}

import java.util.Scanner;

class AgeException extends Exception{
    AgeException(String msg){ //parametrize constructor
        super(msg);
    }
}
class MyException{
    public static void main(String[]args){
        System.out.println("enter your age :");
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        try{
            if(age<0){
                throw new AgeException(" Incorrect(Negative age)");
            }
            else{
                System.out.println("Correct age!!!");
            }
        }catch (AgeException e){
            System.out.println(e.getMessage());
        }
    }
}