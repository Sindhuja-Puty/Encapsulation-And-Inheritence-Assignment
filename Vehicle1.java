class Vehicle{
    private String brand;
    private int speed;

    public void setDetails(String brand , int speed){
        this.brand = brand;
        this.speed = speed;
    }
    public String getBrand(){
        return brand;
    }
    public int getSpeed(){
        return speed;
    }
}
class Car extends Vehicle{
    private String fuelType;

    public void setFuelType(String fuelType){
        this.fuelType = fuelType;
    }
    public void display(){
        System.out.println(getBrand() + " " +getSpeed() + " " +fuelType);
    }
}
public class Vehicle1{
    public static void main(String[] args) {
        Car c1 = new Car();
        c1.setDetails("Toyota", 80);
        c1.setFuelType("Disel");

        c1.display();
    }
}
