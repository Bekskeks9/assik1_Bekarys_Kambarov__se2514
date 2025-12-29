public abstract class Pet {

     protected String breed;
     protected String color;
     protected int age;

     public Pet(String breed, String color, int age) {
          this.breed = breed;
          this.color = color;
          this.age = age;
     }

     public int getAge() {
          return age;
     }

     public String getBreed() {
          return breed;
     }

     public abstract String getType();

     public abstract String sound();

     @Override
     public String toString() {
          return getType() + " | " + breed + " | " + color + " | age " + age;
     }

     @Override
     public boolean equals(Object o) {
          if (this == o) return true;
          if (!(o instanceof Pet)) return false;
          Pet p = (Pet) o;
          return age == p.age && breed.equals(p.breed);
     }

     @Override
     public int hashCode() {
          return breed.hashCode() + age;
     }
}

