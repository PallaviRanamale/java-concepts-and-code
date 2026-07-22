public class SavingAccount extends Account{
    private double minbalance;
    private int limit;

    public double getMinbalance() {
        return minbalance;
    }

    public void setMinbalance(double minbalance) {
        this.minbalance = minbalance;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    @Override
    public boolean withdraw(double amount) {
        if((balance-amount)>minbalance){
            balance -= amount;
            return true;
        }
        else {
            return false;
        }

    }
}
