public class Motorcycle extends Vehicle{
    private boolean hasSidecar;
    public void move()
    {
        System.out.println("Motocicleta se misca");
    }
    public Motorcycle(String brand,double speed,String id,int mileage,boolean hasSidecar)
    {
        super(brand,speed,id,mileage);
        this.hasSidecar=hasSidecar;
    }

    @Override
    public double rentalPrice(int days) {
        double price=30*days;
        if(hasSidecar)
        {
            price+=15.0*days;
        }
        return price;
    }

    @Override
    public boolean needsService() {
        return this.getMileage()>=6000;
    }
}
