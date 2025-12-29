public class Parrot extends Pet {

    public Parrot(String breed, String color, int age) {
        super(breed, color, age);
    }

    @Override
    public String getType() {
        return "Parrot";
    }

    @Override
    public String sound() {
        return "Squawk";
    }
}

