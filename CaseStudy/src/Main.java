import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        SavingAccount a =new SavingAccount();
        Bank bm = new Bank();
        bm.createAcc();
        int ch;
        do{
            System.out.println("display Account\n2.check balance\n3.deposit\n4.withdraw\n5.change limit\n6.exit");
            System.out.println("Enter choice :");
            ch = sc.nextInt();
            switch (ch){
                case 1:
                    bm.display();
                    break;
                case 2:
                    bm.balance();
                    break;
                case 3:
                    System.out.println("Enter amount :");
                    double am = sc.nextDouble();
                    bm.deposite(am);
                    break;
                case 4:
                    bm.withdraw();
                    break;
                case 5:
                    System.out.println("Limit :");
                    int lm = sc.nextInt();
                    a.setLimit(lm);
                case 6:
                    System.out.println("Exit");
                    break;
                default:
                    break;
            }
        }while(ch!=6);
    }
}