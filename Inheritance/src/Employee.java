import java.util.Scanner;

public class Employee {
    String Emp_name, address,mail_id;
    int Emp_id;
    double mobile_no,basicPay;
    String Emp_role;

    public String getEmp_name() {
        return Emp_name;
    }

    public String getAddress() {
        return address;
    }

    public String getMail_id() {
        return mail_id;
    }

    public void setEmp_name(String emp_name) {
        Emp_name = emp_name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setMail_id(String mail_id) {
        this.mail_id = mail_id;
    }

    public void setEmp_id(int emp_id) {
        Emp_id = emp_id;
    }

    public void setMobile_no(double mobile_no) {
        this.mobile_no = mobile_no;
    }

    public void setEmp_role(String emp_role) {
        Emp_role = emp_role;
    }

    public int getEmp_id() {
        return Emp_id;
    }

    public double getMobile_no() {
        return mobile_no;
    }

    public String getEmp_role() {
        return Emp_role;
    }

    public double getBasicPay() {
        return basicPay;
    }

    public void setBasicPay(double basicPay) {
        this.basicPay = basicPay;
    }

    public void getInfo(){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter name :");
        Emp_name = sc.nextLine();
        setEmp_name(Emp_name);

        System.out.println("Enter Employee ID :");
        Emp_id = sc.nextInt();
        setEmp_id(Emp_id);

        System.out.println("Enter Employee address :");
        address = sc.next();
        setAddress(address);

        System.out.println("Enter Employee Mobile no. :");
        mobile_no = sc.nextDouble();
        setMobile_no(mobile_no);

        System.out.println("Enter Employee EmailID  :");
        mail_id = sc.next();
        setMail_id(mail_id);

        System.out.println("Enter Employee Basic Pay :");
        basicPay = sc.nextDouble();
        setBasicPay(basicPay);


    }
    public void displaySalarySlip(double BP ){
        double DA, HRA,PF,Club,gross_salary,net_salary;
        DA= 0.97*BP;
        HRA = 0.10*BP;
        Club= 0.001*BP;
        PF = 0.12*BP;
        gross_salary = DA +HRA+BP;
        net_salary=gross_salary-(Club+PF);
        System.out.println("****************************** EMPLYOEE DETAILS **************************************");
        System.out.println("Name :"+getEmp_name());
        System.out.println("Employee ID :"+getEmp_id());
        System.out.println("Address : "+getAddress());
        System.out.println("Mobile no :"+getMobile_no());
        System.out.println("Email ID :"+getMail_id());
        System.out.println("Employee Role :"+getEmp_role());
        System.out.println("****************************** SALARY DETAILS *****************************************");
        System.out.println("Basic Pay :"+getBasicPay());
        System.out.println("DA :"+DA);
        System.out.println("HRA :"+HRA);
        System.out.println("PF :"+PF);
        System.out.println("Club :"+Club);
        System.out.println("Gross Salary :"+gross_salary);
        System.out.println("Net Salary :"+net_salary);
        System.out.println("***************************************************************************************");
    }
}
