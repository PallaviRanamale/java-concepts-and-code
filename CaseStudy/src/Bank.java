import java.util.Scanner;

public class Bank {
    Scanner sc =new Scanner(System.in);
    SavingAccount s= new SavingAccount();
    Customer c=new Customer();

    public void createAcc(){
        System.out.println("enter name :");
        String name = sc.next();
        c.setName(name);

        System.out.println("enter age :");
        int age = sc.nextInt();
        c.setAge(age);

        s.setObj(c);
        System.out.println("Enter balance :");
        double balance = sc.nextDouble();
        s.setBalance(balance);

        System.out.println("min balance :");
        double mb = sc.nextDouble();
        s.setMinbalance(mb);

        System.out.println("limit :");
        int limit = sc.nextInt();
        s.setLimit(limit);
    }

    void withdraw(){
        System.out.println("Amount :");
        double am = sc.nextDouble();
        if(am>s.getLimit()){
            System.out.println("not possible ");
        }
        else{
            if(s.withdraw(am)==true){
                System.out.println("Succeful "+s.getBalance());
            }
        }

    }

    void deposite(double amount){
        double bal = s.getBalance()+amount;
        s.setBalance(bal);
    }

    void balance(){
        System.out.println("Balance :"+s.getBalance());
    }

    void display(){
        System.out.println("name :"+c.getName());
        System.out.println("age :"+c.getAge());
        System.out.println("Id :"+s.getId());
        System.out.println("Balance :"+s.getBalance());
        System.out.println("min Balace :"+s.getMinbalance());
    }
}
