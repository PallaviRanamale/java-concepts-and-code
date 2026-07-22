import java.util.Scanner;

public class Main {
    public static void main(String[] args)
    {
       Car car = null;
       CarFactory fcar = new CarFactory();
        Scanner sc =new Scanner(System.in);
       int ch;

           System.out.println("1.Hatchback\n2.Sedan\nEnter your choice:");
           ch = sc.nextInt();
           switch (ch){
               case 1:
                   car = fcar.factory("1");
                   break;
               case 2:
                   car = fcar.factory("2");
                   break;

           }

        car.AllocatingAccessories();
        car.addInterior();
       car.addExterior();
    }
}