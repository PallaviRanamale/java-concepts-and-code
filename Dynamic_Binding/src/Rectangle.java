import java.util.Scanner;

public class Rectangle extends shape{
    Scanner sc = new Scanner(System.in);
    @Override
    public void input() {
        System.out.println("Enter length of Rectangle :");
        l=sc.nextDouble();
        System.out.println("Enter breadth of rectangle :");
        b = sc.nextDouble();
    }

    @Override
    public double compute_area() {
        double area;
        area = l*b;
        return area;
    }
}