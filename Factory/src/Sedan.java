public class Sedan implements Car{

    @Override
    public void AllocatingAccessories() {
        System.out.println("Adding sedan accessories");
    }

    @Override
    public void addInterior() {
        System.out.println("Adding interior");
    }

    @Override
    public void addExterior() {
        System.out.println("Adding exterior :");
    }
}
