public class CarFactory {
     Car factory(String op){
        if("1".equals(op)){
            return new HatchBack();
        } else if ("2".equals(op)) {
            return new Sedan();
        }
        return null;
     }
}
