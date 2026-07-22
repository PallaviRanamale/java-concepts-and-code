import java.util.Scanner;

public class Main {

    static int menu2(){
        Scanner sc = new Scanner(System.in);
        System.out.println("1.Display Book\n2.Order Books\n3.Display sale\nExit");
        System.out.println("Enter your choice :");
        int ch1 = sc.nextInt();
        return ch1;
    }
    static int menu3(){
        Scanner sc =new Scanner(System.in);
        System.out.println("1.Display Magazine\n2.Order Magazine\n3.Receive issue\n4.Display total\n5.Exit");
        System.out.println("Enter your choice :");
        int ch2 = sc.nextInt();
        return ch2;
    }
    static int menu1(){
        Scanner sc =new Scanner(System.in);
        System.out.println("1.Book\n2.Magazine");
        System.out.println("Enter your choice :");
        int ch = sc.nextInt();
        return ch;
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        Publication[] pubArray = new Publication[20];
        pubArray[0]= new Book("Book1",150,10,"Author1");
        pubArray[1]=new Magazine("Magazine1",100,20);
        pubArray[2]=new Book("Book2",200,20,"Author2");
        pubArray[3]=new Magazine("Magazine2",80,5);

        int ch0 = menu1();
        if(ch0==1){
            while(true){
                int cho = menu2();
                switch (cho){
                    case 1:
                        for(Publication i:pubArray){
                            if(i instanceof Book){
                                ((Book) i).display();
                            }
                        }
                        break;
                    case 2:

                }
            }
        }

    }
}