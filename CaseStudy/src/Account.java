public abstract class Account {
    protected double balance;
    protected int Id;
    protected String type;

    public double getBalance() {
        return balance;
    }

    public int getId() {
        return Id;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setId(int id) {
        Id = id;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setObj(Customer obj) {
        this.obj = obj;
    }

    public String getType() {
        return type;
    }

    public Customer getObj() {
        return obj;
    }

    protected Customer obj;
    public abstract boolean withdraw(double amount);

}
