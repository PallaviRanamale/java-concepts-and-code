public interface Vehicle {
     int changeSpeed(int increase_speed);
     int changeGear(int newGear);
     int applyBreak();
     static boolean validateSpeed(int speed, int maxSpeed){
         if(speed>maxSpeed){
             System.out.println("OverSpeeding !!!");
             return false;
         } else if (speed<=0) {
             System.out.println("Vehicle stopped!!!");
             return false;
         }
         return true;
     }

     static  boolean validateGear(int gear,int maxGear){
         if(gear>maxGear){
             System.out.println("Invalid gear");
             return false;
         } else if (gear<0) {
             return false;
         }
         return  true;
     }
}
