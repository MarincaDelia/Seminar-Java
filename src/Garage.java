public class Garage {
    private Vehicle[] fleet;
    private int size;
    public Garage(int capacity)
    {
        fleet=new Vehicle[capacity];
        size=0;
    }

    //add(Vehicle v) → fails if full OR duplicate id
    public void add(Vehicle v)
    {
        if(size>= fleet.length)
        {
            System.out.println("Garajul este plin!");
            return;
        }
        if(findById(v.getId())!=null)
        {
            System.out.println("Id-ul "+v.getId()+" exista deja");
            return;
        }
        fleet[size]=v;
        size++;
    }

    //findById(String id) → returns Vehicle or null
    public Vehicle findById(String id)
    {
        for(int i=0;i<size;i++)
        {
            if(fleet[i].getId().equals(id))
            {
                return fleet[i];
            }
        }
        return null;
    }


    //rentById(String id)
    public void rentById(String id)
    {
        Vehicle v=findById(id);
        if(v!=null)
        {
            try
            {
                v.rent();
                System.out.println("Vehiculul cu id-ul:"+id+" a fost inchiriat");
            }
            catch(IllegalStateException e)
            {
                System.out.println("Vehiculul cu id-ul:"+id+" nu a fost gasit ");
            }
        }
    }

    //returnById(String id, int drivenKm)
    public void returnById(String id, int drivenKm)
    {
        Vehicle v = findById(id);
        if (v != null)
        {
            try
            {
                v.returnVehicle(drivenKm);
                System.out.println("Vehiculul " + id + " a fost returnat.");
            }
            catch (Exception e)
            {
                System.out.println("Eroare la returnare: " + e.getMessage());
            }
        }
        else
        {
            System.out.println("Eroare: Vehiculul " + id + " nu a fost găsit.");
        }
    }

    //printAvailable()
    public void printAvailable()
    {
        System.out.println("--- Vehicule Disponibile ---");
        for (int i = 0; i < size; i++)
        {
            if (!fleet[i].isRented())
            {
                System.out.println(fleet[i].getBrand() + " (ID: " + fleet[i].getId() + ")");
            }
        }
    }

    //printNeedsService()
    public void printNeedsService()
    {
        System.out.println("--- Vehicule care necesită Service ---");
        for (int i = 0; i < size; i++)
        {
            if (fleet[i].needsService())
            {
                System.out.println(fleet[i].getBrand() + " (Rulaj: " + fleet[i].getMileage() + " km)");
            }
        }
    }

    //printRentalEstimate(String id, int days)
    public void printRentalEstimate(String id, int days)
    {
        Vehicle v = findById(id);
        if (v != null)
        {
            System.out.println("Estimare preț pentru " + v.getBrand() + " (" + days + " zile): " + v.rentalPrice(days) + " RON");
        }
    }

}
