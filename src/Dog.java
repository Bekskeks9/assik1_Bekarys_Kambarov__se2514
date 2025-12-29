public class Dog extends Pet {

    public Dog(String breed, String color, int age) {
        super(breed, color, age);
    }

    @Override
    public String getType() {
        return "Dog";
    }

    @Override
    public String sound() {
        return "Woof";
    }
}

