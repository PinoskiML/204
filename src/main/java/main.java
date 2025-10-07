import java.io.FileWriter;
import java.io.IOException;

public class main {
    public static void main(String[] args) throws IOException {

        Person person1 = new Person(1, "John Doe", 30, "Developer");
        Person person2 = new Person(2,"Jimmy J Jackson Jr", 33, "Drover");

        Person clonedPerson = PersonsList.clone(person2);

        // Write the cloned person to a file
        PersonsList.writeToFile(clonedPerson, "lab204.txt");

    }
}
