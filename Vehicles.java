public class Vehicles {
    String color;
    String model;

    void display() {
        System.out.println("Color: " + color + ", Model: " + model);
    }

    public static void main(String[] args) {
        Vehicles car = new Vehicles();
        Vehicles bus = new Vehicles();

        car.color = "Red";
        car.model = "LandCruiser";
        car.display();

        bus.color = "Blue";
        bus.model = "Noah";
        bus.display();
    }
}
