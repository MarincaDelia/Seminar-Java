public abstract class Vehicle {
    private String brand;
    private double speed;

    private String id;
    private int mileage;
    private boolean rented;

    public Vehicle(){}

    public Vehicle(String brand,double speed,String id, int mileage)
    {
        this.brand=brand;
        this.speed=speed;
        this.id=id;
        this.mileage=mileage;
        this.rented=false;//vehiculul nu este inchiriat la creare
    }

    public String getBrand()
    {
        return brand;
    }
    public void setBrand(String brand)
    {
        this.brand=brand;
    }
    public double getSpeed()
    {
        return speed;
    }
    public void setSpeed(double speed)
    {
        this.speed=speed;
    }
    public int getMileage()
    {
        return mileage;
    }
    public String getId()
    {
        return id;
    }
    public boolean isRented()
    {
        return rented;
    }

    public void rent()
    {
        if(this.rented)
        {
            throw new IllegalStateException("Vehiculul este deja inchiriat!");
        }
        this.rented=true;
    }

    public void returnVehicle(int drivenKm)
    {
        if(!this.rented)
        {
            throw new IllegalStateException("Vehiculul nu este inchiriat");
        }
        if(drivenKm<0)
        {
            throw new IllegalArgumentException("nr de km nu trebuie sa fie negativ");
        }
        mileage+=drivenKm;
        rented=false;
    }

    public abstract void move();
    public abstract boolean needsService();
    public abstract double rentalPrice(int days);
}
