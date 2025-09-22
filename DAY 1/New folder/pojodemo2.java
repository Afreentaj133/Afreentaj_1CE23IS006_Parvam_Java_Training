public class PojoDemo {
    public static void main(String args[]) {
        
        Car car1 = new Car();
        Car car1 = new Car();
        car1.setName(name:"123");
        car1.setModel( model:"zvb");
        car1.setYearOfManufacture(yearOfManufacture:2021);

        Car car2 = new Car();
        Car car2 = new Car();
        car2.setName(name:"abc");
        car2.setModel( model:"vjb");
        car2.setYearOfManufacture(yearOfManufacture:2022);

        Car car3 = new Car();
        car3.setName(name:"abc");
        car3.setModel( model:"vjb");
        car3.setYearOfManufacture(yearOfManufacture:2023);
        
        List<Car> cars = new ArrayList<>();
        cars.add(car1);
        cars.add(car2);
        cars.add(car3);

      
        cars.sort((c1, c2) -> c2.getYearOfManufacture() - c1.getYearOfManufacture());

        
        System.out.println("Cars in descending order of Year of Manufacture:");
        for (Car car : cars) {
            System.out.println(car);
        }
    }
}

class Car {
    private String name;
    private String model;
    private int yearOfManufacture;

   
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public int getYearOfManufacture() { return yearOfManufacture; }
    public void setYearOfManufacture(int yearOfManufacture) { this.yearOfManufacture = yearOfManufacture; }

    @Override
    public String toString() {
        return "Car{name=" + name + ", model=" + model + ", year=" + yearOfManufacture + "}";
    }
} 


