import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class PersonsList {
    private List<Person> personList;

    public PersonsList(){
        this.personList = new ArrayList<>();

    }

    public void addPerson (Person person){
        if (person != null){
            this.personList.add(person);
        }
    }




    public static Person clone (Person person){
        if (person == null){
            return  null;
        }

        Integer originalPersonId = person.getId();
        Integer clonedPersonId = originalPersonId +1000; //  makes new id for cloned person, in this case 1000 + original id Number
        Person clonedPerson = new Person(clonedPersonId , person.getName(), person.getAge(), person.getOccupation());
        System.out.println(clonedPerson);
        //this.personList.add(clonedPerson);
        return clonedPerson;
    }


    public static void writeToFile(Person person, String filename) {
        if (person == null) {
            return;
        }

        try (FileWriter writer = new FileWriter(filename, true)) {
            writer.write(person.toString() + "\n");
            System.out.println("Successfully wrote person to file: " + filename);
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }


}
