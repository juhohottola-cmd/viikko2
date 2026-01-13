package viikon2tehtavat;


public class Car {
    private String brand;
    private String model;
    private int speed;

    public Car(String brand, String model, int speed) {
        this.brand = brand;
        this.model = model;
        this.speed = 0;
    }

    public void printSpecs() {
        System.out.println("Auto: " + brand + " " + model + ", Nopeus: " + speed + " km/h");
    }
    public void accelerate(int newSpeed) {
        if(newSpeed < 0) {
            newSpeed = 0;
        }
        this.speed = newSpeed;
    }

    public int getSpeed() {
        return speed;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }
    public void setModel(String model) {
        this.model = model;
    }

}
