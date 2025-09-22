

public class PojoDemo {
    public static void main(String args[]) {
        Car car = new Car();

        // Using setters
        car.setName("Java");
        car.setModel("ABC");
        car.yearOfManufacture

        // Using getters
        System.out.println("Car Name: " + car.getName());
        System.out.println("Car Model: " + car.getModel());

        // Using toString
        System.out.println(car);
    }
}

class Car {
    private String name;
    private String model;

    // Getter and Setter for name
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    // Getter and Setter for model
    public String getModel() {
        return model;
    }
    public void setModel(String model) {
        this.model = model;
    }

    // ToString method
    @Override
    public String toString() {
        return "Car{name=" + name + ", model=" + model + "}";
    }
}