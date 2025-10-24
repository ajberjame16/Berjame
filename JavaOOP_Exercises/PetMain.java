// 29. Pet, Dog, Bird
class Pet {
    String name, species;
    int age;
    public Pet(String name, String species, int age) {
        this.name = name; this.species = species; this.age = age;
    }
    public void display() {
        System.out.println(name + " (" + species + "), age: " + age);
    }
    public int ageInHumanYears() { return age * 7; }
}
class Dog extends Pet {
    String favToy;
    public Dog(String name, String species, int age, String favToy) {
        super(name, species, age); this.favToy = favToy;
    }
    public void display() {
        super.display();
        System.out.println("Favorite toy: " + favToy);
    }
}
class Bird extends Pet {
    int wingspan;
    public Bird(String name, String species, int age, int wingspan) {
        super(name, species, age); this.wingspan = wingspan;
    }
    public void display() {
        super.display();
        System.out.println("Wingspan: " + wingspan + " cm");
    }
}

public class PetMain {
    public static void main(String[] args) {
        Dog d = new Dog("Buddy", "Dog", 5, "Bone");
        Bird b = new Bird("Tweety", "Bird", 2, 25);
        d.display();
        b.display();
        System.out.println("Dog age in human years: " + d.ageInHumanYears());
        System.out.println("Bird age in human years: " + b.ageInHumanYears());
    }
}
