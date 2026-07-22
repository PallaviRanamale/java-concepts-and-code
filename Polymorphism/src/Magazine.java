public class Magazine extends Publication{

    Magazine(String title, double price, int copies) {
        super(title, price, copies);
    }
    public int orderQty;

    public int getOrderQty() {
        return orderQty;
    }

    public int getCurrentissue() {
        return currentissue;
    }

    private int currentissue;

    public double getTotal() {
        return total;
    }

    public void setOrderQty(int orderQty) {
        this.orderQty = orderQty;
    }

    public void setCurrentissue(int currentissue) {
        this.currentissue = currentissue;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    private  double total =0;

    public void saleCopy(int qty){
        setTotal(getTotal()+(qty*price));
        System.out.println("Total Magazine sale :"+(qty*price));
    }
    public void orderMagazine(int pCopies){
        setCopies(getCopies()-pCopies);
    }
    public void reciveissue(){
        setCurrentissue(getCurrentissue()+1);
    }


}
