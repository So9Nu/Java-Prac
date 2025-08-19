public class Apple extends Fruit{
    String name,taste;

    public Apple(String name, String taste)
    {
        this.name=name;
        this.taste=taste;
    }

    @Override
    public void eat() {

        System.out.println("name" + name);
        System.out.println("taste" + taste);
    }
}
