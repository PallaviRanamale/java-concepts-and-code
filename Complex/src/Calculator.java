public class Calculator {
    public Complex additionComp(Complex C1, Complex C2){
        Complex C3 = new Complex();
        double addReal = C1.getReal()+C2.getReal();
        double addImg = C1.getImg()+C2.getImg();
        C3.setReal(addReal);
        C3.setImg(addImg);
        return C3;
    }
    public Complex subtractionComp(Complex C1, Complex C2){
        Complex C3 = new Complex();
        double subReal = C1.getReal()-C2.getReal();
        double subImg = C1.getImg()-C2.getImg();
        C3.setReal(subReal);
        C3.setImg(subImg);
        return C3;
    }

    public Complex multiplicationComp(Complex C1, Complex C2){
        Complex C3= new Complex();
        double mulReal= (C1.getReal()*C2.getReal())-(C1.getImg()*C2.getImg());
        double mulImg = (C1.getImg()*C2.getReal())+(C1.getReal()*C2.getImg());
        C3.setReal(mulReal);
        C3.setImg(mulImg);
        return C3;
    }

    public Complex divisionComp(Complex C1, Complex C2) {
        Complex C3 = new Complex();
        double divReal = ((C1.getReal()*C2.getReal())+(C1.getImg()*C2.getImg()))/((C2.getReal()*C2.getReal())+C2.getImg()*C2.getImg());
        double divImg = ((C2.getReal()*C1.getImg())-(C1.getReal()*C2.getImg()))/((C2.getReal()*C2.getReal())+C2.getImg()*C2.getImg());
        C3.setImg(divReal);
        C3.setImg(divImg);
        return C3;
    }

    String showNum(Complex C){
        return (C.getReal()+"+ i"+C.getImg());
    }
}
