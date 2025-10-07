package day12aug;

class Person implements Cloneable {
    String name;
    int age;
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}

public class Rough {
    public static void main(String[] args) {
        try {
            Person person1 = new Person("Alice", 25);
            Person person2 = (Person) person1.clone();

            System.out.println("Original: " + person1);
            System.out.println("Clone: " + person2);
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
    }
}
