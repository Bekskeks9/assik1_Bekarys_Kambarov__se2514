import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Shelter shelter = new Shelter("Love Pet", "Mangilik eli 19", 5);


        Pet laika = new Dog("English Terrier", "Yellow", 1);
        Pet mike  = new Parrot("Brazilian Blue", "Blue", 2);
        Pet rex   = new Dog("German Shepherd", "Black", 4);


        shelter.addPet(laika);
        shelter.addPet(mike);
        shelter.addPet(rex);


        System.out.println("=== ALL PETS ===");
        for (Pet p : shelter.getAllPets()) {
            System.out.println(p);
        }


        System.out.println("\n=== SEARCH BY BREED ===");
        Pet found = shelter.findByBreed("German Shepherd");
        System.out.println(found);


        System.out.println("\n=== FILTER: AGE >= 2 ===");
        ArrayList<Pet> olderPets = shelter.filterByAge(2);
        for (Pet p : olderPets) {
            System.out.println(p);
        }


        System.out.println("\n=== SORTED BY AGE ===");
        shelter.sortByAge();
        for (Pet p : shelter.getAllPets()) {
            System.out.println(p);
        }


        System.out.println("\n=== POLYMORPHISM DEMO ===");
        for (Pet p : shelter.getAllPets()) {
            System.out.println(p.getType() + " makes sound: " + p.sound());
        }
    }
}
