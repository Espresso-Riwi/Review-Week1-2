import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Person p1 = new Person();
        Person p2 = new Person();
        Person p3 = new Person();

        p1.setName("Alex");
        p1.setAge(17);

        p2.setName("Juan");
        p2.setAge(24);

        p3.setName("Sandra");
        p3.setAge(42);

        System.out.println("Name: "+p1.getName()+" Age: "+p1.getAge());
        System.out.println("Name: "+p2.getName()+" Age: "+p2.getAge());
        System.out.println("Name: "+p3.getName()+" Age: "+p3.getAge());

        System.out.println("///////////////////////////////////////////////////////////////////////////////");

        ArrayList<Person> p = new ArrayList<>();
        p.add(p1); p.add(p2); p.add(p3);

        for (Person person : p){
            if (person.getAge() >= 18){
                System.out.println("Name: "+person.getName()+" Age: "+person.getAge());
            }
        }

        System.out.println("///////////////////////////////////////////////////////////////////////////////");

        Agenda a = new Agenda();
        a.agenda.put("Juan", "123456");
        a.agenda.put("Miguel", "321987");
        a.agenda.put("Nicolas", "456987");

        Scanner sc = new Scanner(System.in);
        System.out.print("Search by name: ");
        String name = sc.nextLine();

        a.agenda.forEach((k, v) -> {
            if (k.equalsIgnoreCase(name)){
                System.out.println("Number: "+v);
            }
        });

        System.out.println("///////////////////////////////////////////////////////////////////////////////");

        ArrayList<Animal> animal = new ArrayList<>();

        Dog d = new Dog();
        Cat c = new Cat();

        animal.add(d);
        animal.add(c);


        for (Animal animalSound : animal){
            animalSound.makeSound();
        }

        System.out.println("///////////////////////////////////////////////////////////////////////////////");


        HashMap<String, Integer> wordCounter = new HashMap<>();
        ArrayList<String> words = new ArrayList<>();

        words.add("Hello");
        words.add("Hi");
        words.add("Depends");
        words.add("Hello");
        words.add("Hello");
        words.add("Depends");
        words.add("Hello");

        int times;

        System.out.println(words.size());

        for (int i = 0; i < words.size(); i++) {
            times = 0;
            for (String word : words) {
                if (words.get(i).equals(word)) {
                    times += 1;
                }
                wordCounter.put(words.get(i), times);

                System.out.println(word);
            }
        }

        wordCounter.forEach((k, v) -> System.out.println("Word: "+k+" Times: "+v));
    }
}