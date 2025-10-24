// 2. Dog example
class Dog {
    private String name, breed;
    public Dog(String name, String breed) {
        this.name = name; this.breed = breed;
    }
    public void setName(String name) { this.name = name; }
    public void setBreed(String breed) { this.breed = breed; }
    public String toString() { return "Name: " + name + ", Breed: " + breed; }
}

public class DogMain {
    public static void main(String[] args) {
        Dog d1 = new Dog("Buddy", "Labrador");
        Dog d2 = new Dog("Max", "Beagle");
        d1.setName("Charlie");
        d2.setBreed("Poodle");
        System.out.println(d1);
        System.out.println(d2);
    }
}