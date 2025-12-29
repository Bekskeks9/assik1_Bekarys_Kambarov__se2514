import java.util.ArrayList;
import java.util.Comparator;

public class Shelter {

    private String name;
    private String location;
    private int branches;

    private ArrayList<Pet> pets = new ArrayList<>();

    public Shelter(String name, String location, int branches) {
        this.name = name;
        this.location = location;
        this.branches = branches;
    }

    public void addPet(Pet pet) {
        pets.add(pet);
    }

    public ArrayList<Pet> getAllPets() {
        return pets;
    }

    public Pet findByBreed(String breed) {
        for (Pet p : pets) {
            if (p.getBreed().equals(breed)) {
                return p;
            }
        }
        return null;
    }

    public ArrayList<Pet> filterByAge(int minAge) {
        ArrayList<Pet> result = new ArrayList<>();
        for (Pet p : pets) {
            if (p.getAge() >= minAge) {
                result.add(p);
            }
        }
        return result;
    }

    public void sortByAge() {
        pets.sort(Comparator.comparingInt(Pet::getAge));
    }
}

