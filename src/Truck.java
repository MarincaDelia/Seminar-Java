public class Truck extends Vehicle{
    private double loadCapacity;
    public void move()
    {
        System.out.println("Camionul se misca");
    }
    public Truck(String brand,double speed,String id,int mileage,double loadCapacity)
    {
        super(brand, speed,id,mileage);
        this.loadCapacity=loadCapacity;
    }

    @Override
    public boolean needsService() {
        return this.getMileage()>=15000;
    }

    @Override
    public double rentalPrice(int days) {
        return (80 +0.02*loadCapacity)*days;
    }
}
