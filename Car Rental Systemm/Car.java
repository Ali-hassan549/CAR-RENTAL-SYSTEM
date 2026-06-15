public class Car {
    private String id;
    private String name;
    private double rentPerDay;
    private boolean available;

    public Car(String id, String name, double rentPerDay) {
        this.id = id;
        this.name = name;
        this.rentPerDay = rentPerDay;
        this.available = true;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getRentPerDay() { return rentPerDay; }
    public boolean isAvailable() { return available; }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}