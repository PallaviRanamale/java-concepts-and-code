public class Publication {
    String title;
    double price;
    int copies;

    public String getTitle() {
        return title;
    }

    public double getPrice() {
        return price;
    }

    public int getCopies() {
        return copies;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setCopies(int copies) {
        this.copies = copies;
    }

    void saleCopy(int copies){
        setCopies(getCopies()-copies);
        System.out.println("The Total Publication sale :"+getCopies()*getPrice());
    }
    Publication(String title, double price,int copies){
        setTitle(title);
        setPrice(price);
        setCopies(copies);
    }

    public void display(){
        System.out.println("----------------------------------------");
        System.out.println("Title :"+getTitle());
        System.out.println("Price :"+getPrice());
        System.out.println("Copies :"+getCopies());
    }


}
