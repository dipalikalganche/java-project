package oopsbasic;
class Car{
    String color="Red";
    int speed=40;
    int number=50;// instance variable

    void drive(){
        int number=10;
        System.out.println("car is running "+number);
    }

    void displayCar(){
        System.out.println("car is running "+number);

        System.out.println("color of car is: " + color +" and speed is: "+speed);
    }
}
public class LaunchClass {
    public static void main(String[] args) {
        Car c1 = new Car();

     c1.drive();
        c1.displayCar();
    }
}
