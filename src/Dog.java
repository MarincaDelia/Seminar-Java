public class Dog extends Animal implements IBehaviour{

    public Dog(){super();}
    public Dog(String name, int age)
    {
       super(name, age);
    }

    @Override
    void sound()
    {
        System.out.println("Dog barks");
        super.sound();
    }
    @Override
    public void breath()
    {
        System.out.println();
    }
}
