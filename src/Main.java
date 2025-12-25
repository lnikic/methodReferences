import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

class Greeter{
    public void greet(String n) {
        System.out.println("Hello " + n);
    }
}

public class Main {
    public static void main(String[] args) {

        // 1. Reference to a static method
        List<String> coffees = List.of("Cappuccino ",
                "Americano ", "Espresso ", "Cortado ",
                "Mocha ", "Flat White ", "Latte \n");
//        coffees.forEach(s -> System.out.println(s));
        coffees.forEach(System.out::print);
        //In this example, System.out::println is a method reference.
        // It's saying "use the println method of System.out for each element".

        // 2. Reference to an instance method of a particular object
        Greeter greeter = new Greeter();
        List<String> names = List.of("Dan", "Jen", "Isabella","Juliana");
//        names.forEach(s -> greeter.greet(s));
        names.forEach(greeter::greet);
        //Here, greeter::greet is referring to the greet method of our greeter object.
        // It's a more concise way to say "for each name, call the greet method of the greeter object".

        // 3. Reference to an instance method of an arbitrary object of a particular type
        List<String> team = Arrays.asList("Tasha", "Dan", "Josh", "DaShaun", "Cora", "Whitney", "Cote");
//        team.sort((s1, s2) -> s1.compareTo(s2));
        team.sort(String::compareTo);
        System.out.println(team);
        //In this case, String::compareTo is saying "use the compareTo method of String objects".
        // Java figures out that it should call compareTo on the first string, passing the second string as an argument.

        // 4. Reference to a constructor
        List<String> newNames = Arrays.asList("Alice", "Bob", "Charlie");
//        List<Person> person = newNames.stream()
//                .map(n -> new Person(n))
//                .collect(Collectors.toList());

        List<Person> person = newNames.stream()
                .map(Person::new)
                .toList();
        System.out.println(person);
        // Here, Person::new is a reference to the Person constructor that takes a String argument.
        // It's a concise way to say "create a new Person object for each name".
    }
}