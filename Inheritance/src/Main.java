import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ch;
        do{
           System.out.println("1.Programmer\n2.Team Leader\n3.Assistant Manager\n4.Project Manajer\n5.Exit");
           System.out.println("Enter Your choice :");
           ch = sc.nextInt();
           switch (ch){
               case 1:
                   Programmer p= new Programmer();
                   p.getInfo();
                   p.displaySalarySlip(p.getBasicPay());
                   break;

               case 2:
                   Team_Lead t = new Team_Lead();
                   t.getInfo();
                   t.displaySalarySlip(t.basicPay);
                   break;

               case 3:
                   Assistant_Project_Manager a= new Assistant_Project_Manager();
                   a.getInfo();
                   a.displaySalarySlip(a.getBasicPay());
                   break;

               case 4:
                   Projec_Manager pm =new Projec_Manager();
                   pm.getInfo();
                   pm.displaySalarySlip(pm.basicPay);
                   break;

               case 5:
                   System.out.println("Comming out !!!");
                   break;

               default:
                   System.out.println("Wrong choice !!!");
           }
        }while(ch!=5);
    }
}