public class Main {
    public static void main(String[] args) {
        //Vehicle Management System
//        Vehicle v1=new Motorcycle("Yamaha",70);
//        System.out.println(v1.getBrand());
//        System.out.println(v1.getSpeed());
//
//        Vehicle v3=new Car("Skoda",50);
//
//        Vehicle[] vector=new Vehicle[3];
//        vector[0]=new Car("Dacia",150);
//        vector[1]=v1;
//        vector[2]=new Truck("Volvo", 100);
//
//        for(int i=0;i<vector.length;i++)
//        {
//            vector[i].move();
//        }
//
//        Car masina1=new Car("Dacia",100);
//        Car masina2=new Car("Audi",170);
//        if(masina1.equals(masina2))
//        {
//            System.out.println("masinile sunt identice");
//        }
//        else
//        {
//            System.out.println("masinile nu sunt identice");
//        }

        Garage garaj=new Garage(10);
        garaj.add(new Car("Dacia Logan", 160, "CAR-01", 9500, 4));
        garaj.add(new Car("BMW X5", 220, "CAR-02", 12000, 5));
        garaj.add(new Motorcycle("Yamaha", 200, "MOTO-01", 3000, false));
        garaj.add(new Motorcycle("Ural", 120, "MOTO-02", 6500, true));
        garaj.add(new Truck("Volvo FH", 110, "TRK-01", 14000, 20000.0));

        garaj.printRentalEstimate("CAR-01",3);
        garaj.printRentalEstimate("MOTO-02",3);
        System.out.println("\nInchiriem 2 vehicule");
        garaj.rentById("CAR-01");
        garaj.rentById("MOTO-01");
        garaj.rentById("MOTO-01");
        System.out.println();
        garaj.printAvailable();
        System.out.println("\nReturnăm Dacia Logan după o cursă de 600 km:");
        garaj.returnById("CAR-01",600);
        System.out.println();
        garaj.printNeedsService();
    }
}