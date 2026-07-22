import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        Vehicle vehicle = null;
        int ch;
        int ch1;
        do {
            System.out.println("******************** Vehicle ********************");
            System.out.println("1.Car\n2.Bike\n3.Bicycle\n4Exit");
            System.out.println("Enter your choice:");
             ch =sc.nextInt();
            switch (ch){
                case 1:
                    vehicle = new Car();
                    break;
                case 2:
                    vehicle =new Bike();
                    break;
                case 3:
                    vehicle = new bicycle();
                    break;
                case 4:
                    System.out.println("Comming Out!!!");
                    break;
                default:
                    System.out.println("Wrong input!!!");
                    break;
            }
            do {
                System.out.println("**************** Operation *****************");
                System.out.println("1.Increase speed\n2.change Gear\n3.Apply break\n4.Exit");
                System.out.println("Enter your choice:");
                ch1 = sc.nextInt();
                switch (ch1) {
                    case 1:
                        System.out.println("Enter speed :");
                        int speed = sc.nextInt();
                        vehicle.changeSpeed(speed);
                        System.out.println(vehicle);
                        break;
                    case 2:
                        System.out.println("Enter gear :");
                        int gear = sc.nextInt();
                        vehicle.changeGear(gear);
                        System.out.println(vehicle);
                        break;
                    case 3:
                        System.out.println("Applying breaks !!!");
                        vehicle.applyBreak();
                        System.out.println(vehicle);
                        break;
                    case 4:
                        System.out.println("Existing!!!");
                        break;
                    default:
                        System.out.println("Invalid choice!!!");
                        break;
                }
            }while (ch1!=4);

        }while (ch!=4);
    }
}