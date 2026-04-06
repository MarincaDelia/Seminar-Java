public class Car extends Vehicle{
    private int doors;
    public Car(String brand, double speed,String id, int mileage, int doors)
    {
        super(brand,speed,id,mileage);
        this.doors=doors;
    }
    public void move()
    {
        System.out.println("Masina se misca");
    }

    @Override
    public boolean equals(Object o)
    {
        if(this==o)
        {
            return true;
        }
        if(!(o instanceof Car))
        {
            return false;
        }
        Car c=(Car)o;
        return this.getBrand().equals(c.getBrand()) &&
                this.getSpeed()==c.getSpeed();
    }

    @Override
    public double rentalPrice(int days) {
        double price=50.0*days;
        if(this.doors>=4)
        {
            price+=price*0.10;
        }
        return price;
    }

    @Override
    public boolean needsService() {
        return getMileage()>=10000;
    }
}
