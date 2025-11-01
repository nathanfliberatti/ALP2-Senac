package insertionSort;

public class Exemplo3 {
    public static void main(String[] args) {
        Person[] people = new Person[] {
                new Person("Lourenço", "Wilson", 23),
                new Person("Avelar", "João", 25),
                new Person("Antonia", "Maria", 26),
                new Person("Duarte", "Felipe", 27) };
        System.out.println("Objeto desordenado:\n");
        for (Person p : people) {
            System.out.println(p);
        }
        insertionSort(people);
        System.out.println("\nApós a ordenação:\n");
        for (Person p : people) {
            System.out.println(p);
        }
    }
    public static void insertionSort(Person[] people) {
        int in, out;
        for (out = 1; out < people.length; out++) {
            Person temp = people[out];
            in = out;
            while (in > 0 && people[in - 1].getLast().compareTo(temp.getLast()) > 0) {
                people[in] = people[in - 1];
                --in;
            }
            people[in] = temp;
        }
    }
}

class Person {
    private String lastName;
    private String firstName;
    private int age;
    public Person(String lastName, String firstName, int age) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.age = age;
    }
    public String toString() {
        return "Sobrenome: " + lastName + " Primeiro nome: " + firstName + " Idade: " + age;
    }
    public String getLast() {
        return lastName;
    }
}