import java.util.Scanner;

public class Triangle extends shape{
    Scanner sc= new Scanner(System.in);
    @Override
    public void input() {
       System.out.println("Enter height of triangle :");
       l = sc.nextDouble();
       System.out.println("Enter base of triangle:");
       b= sc.nextDouble();
    }

    @Override
    public double compute_area() {
        double area = (l*b)/2;
        return area;
    }
}
