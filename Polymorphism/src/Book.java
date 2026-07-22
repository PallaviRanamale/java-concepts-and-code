public class Book extends Publication{
    Book(String title, double price, int copies, String author){
        super(title,price,copies);
        setAuthor(author);
    }
    String author;
    public String getAuthor() {
        return author;
    }

    public double getTotal() {
        return total;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    private double total;

    public void saleCopy(int qty){
        setTotal(getTotal()+(qty*price));
        System.out.println("Total Book sale :"+(qty*price));
    }

    public void  display(){
        System.out.println("---------------------------");
        System.out.println("Title: "+getTitle());
        System.out.println("Price :"+getPrice());
        System.out.println("Copies :"+getCopies());
        System.out.println("Author :"+getAuthor());
    }

}
