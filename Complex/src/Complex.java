public class Complex {
    double real;

    public void setReal(double real) {
        this.real = real;
    }

    public void setImg(double img) {
        this.img = img;
    }

    double img;
    Complex(){
        real=0;
        img=0;
    }
    Complex(double real,double img){
        this.real = real;
        this.img =  img;
    }

    public double getReal() {
        return real;
    }

    public double getImg() {
        return img;
    }
}
