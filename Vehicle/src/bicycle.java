public class bicycle implements Vehicle{
    private int gear =1,speed;
    @Override
    public int changeSpeed(int increase_speed) {
        if(Vehicle.validateSpeed(increase_speed,100)){
            speed += increase_speed;
        }
        return 0;
    }

    @Override
    public int changeGear(int newGear) {
        if(Vehicle.validateGear(newGear,4)){
            gear = newGear;
        }
        return 0;
    }

    @Override
    public int applyBreak() {
        speed -= 5;
        return 0;
    }
    public String toString(){
        return "\nCar status:\nSpeed :"+speed+"\nGear :"+gear;
    }
}
