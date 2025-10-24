// 1. Person example
class Person {
    private String name;
    private int age;
    public Person(String name, int age) {
        this.name = name; this.age = age;
    }
    public String toString() {
        return "Name: " + name + ", Age: " + age;
    }
}
public class PersonMain {
    public static void main(String[] args) {
        Person p1 = new Person("Alice", 22);
        Person p2 = new Person("Bob", 30);
        System.out.println(p1);
        System.out.println(p2);
    }
}
