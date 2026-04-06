public class Main {
    public static void main(String[] args)//metoda principala a proiectului, orice am face tre sa treaca pe aici
    {
        System.out.println("Hello world!");

        Dog dog1=new Dog();
        System.out.println(dog1.name);
        System.out.println(dog1);

        Dog dog2=new Dog("azorel",5,"cocker");
        System.out.println(dog2);

        Dog dog3=new Dog("Grivei",5,"Maidanez");
        System.out.println(dog3);
    }
}