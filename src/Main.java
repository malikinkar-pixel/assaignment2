import models.*;
import java.util.*;

public class Main {

    public static void printData(Iterable<Person> people) {
        for (Person p : people) {
            System.out.printf(
                    "%s earns %.2f tenge%n",
                    p.toString(),
                    p.getPaymentAmount()
            );
        }
    }

    public static void main(String[] args) {

        ArrayList<Person> people = new ArrayList<>();

        people.add(new Employee(" Ansar", "Malik", "Manager", 27045.78));
        people.add(new Employee("Aruzhan", "Bai", "Developer", 50000));
        people.add(new Student("Ringo", "Nanana", 2.5));
        people.add(new Student(" Lunara", " Aktobe", 3.2));

        Collections.sort(people);
        printData(people);
    }
}
