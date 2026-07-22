import java.util.Scanner;

public class Main {
    String a,b;
    static int num1, num2;
    static int array[] = {12,10,3,1,4,9};
    public static int division(int num1,int num2)throws ArithmeticException{
        if(num2==0){
            throw new ArithmeticException("Divide by zero!!!");
        }
        else{
            return num1/num2;
        }
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter 1si num:");
        String a= sc.next();
        System.out.println("enter 2nd no.:");
        String b= sc.next();
        try{
            num1 = Integer.parseInt(a);
            num2 = Integer.parseInt(b);
            int result = division(num1,num2);
            System.out.println("Division is "+result);
            System.out.println("Enter index of number ehich has to be accessed :");
            int i = sc.nextInt();
            System.out.println("Element at index "+i+" :"+array[i]);

        }catch (NumberFormatException n){
            System.out.println("Please enter integer value only ");
        }catch (ArithmeticException p){
            throw new ArithmeticException("Divide by zero not allowed !!!");
        }catch (ArrayIndexOutOfBoundsException i){
            throw new ArrayIndexOutOfBoundsException("Index is out og bound");
        }catch (Exception e){
            throw new RuntimeException(e);
        }finally {
            System.out.println("In the finally block");
            sc.close();
        }
    }
}