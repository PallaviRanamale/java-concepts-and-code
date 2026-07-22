import java.util.Scanner;

public class Assignment {


    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        Calculator calc = new Calculator();
        System.out.print("Enter real part of 1st num :");
        double realnum1 = sc.nextDouble();
        System.out.println("Enter img part of 1st num :");
        double imgnum1 = sc.nextDouble();
        System.out.println("Enter real part of 2st num :");
        double realnum2 = sc.nextDouble();
        System.out.println("Enter img part of 2st num :");
        double imgnum2= sc.nextDouble();
        Complex result;
        Complex C1 = new Complex(realnum1,imgnum1);
        Complex C2 = new Complex(realnum2,imgnum2);
        System.out.print("\n1st num :"+calc.showNum(C1));
        System.out.print("\n2nd num :"+calc.showNum(C2));
        int ch=1;
        while (ch>0&&ch<5) {
        System.out.println("\n\t\tMenu\n\n\t1.Addition\n\t2.Subtraction\n\t3.Multiplication\n\t4.Division\n\t5.Exit\n\tenter your choice:");
        ch = sc.nextInt();

            switch (ch) {
                case 1:
                    result = calc.additionComp(C1, C2);
                    System.out.println("Addition :" + calc.showNum(result));
                    break;

                case 2:
                    result = calc.subtractionComp(C1, C2);
                    System.out.println("Subtraction :" + calc.showNum(result));
                    break;
                case 3:
                    result = calc.multiplicationComp(C1, C2);
                    System.out.println("Multiplication :" + calc.showNum(result));
                    break;
                case 4:
                    result = calc.divisionComp(C1, C2);
                    System.out.println("Division :" + calc.showNum(result));
                    break;
                case 5:
                    System.out.println("Comming out !!!");
                    break;
                default:
                    System.out.println("Wrong choice !!!");
                    break;
            }

        }

    }

}
