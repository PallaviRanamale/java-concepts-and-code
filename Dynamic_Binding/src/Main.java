import java.awt.*;
import java.util.Scanner;

public class Main {

    static int ch;
    public static int menu(){
        Scanner sc = new Scanner(System.in);
        System.out.println("1.Area of Rectangle\n2.area of triangle\n3.Exit");
        System.out.println("Enter your choice:");
         ch = sc.nextInt();
        return ch;
    }
    public static void main(String[] args) {
       do{
           menu();
           switch (ch){
               case 1:
                   shape r = new Rectangle();
                   r.input();
                   //r.compute_area();
                   System.out.println("Area is:"+r.compute_area());
                   break;
               case 2:
                   shape t = new Triangle();
                   t.input();
                   t.compute_area();
                   System.out.println("Area is:"+t.compute_area());
                   break;

               case 3:
                   System.out.println("Comming out!!!");
                   break;

               default:
                   System.out.println("Wrong input !!!");
                   break;
           }

       }while (ch!=3);
    }
}