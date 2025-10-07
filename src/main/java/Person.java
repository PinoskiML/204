import java.util.Objects;

public class Person {
    private Integer id;
    private String name;
    private Integer age;
    private String occupation;

    public Person(Integer id, String name, Integer age, String occupation) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.occupation = occupation;
    }

    public Person (String name, Integer age, String occupation){
        this.name = name;
        this.age = age;
        this.occupation = occupation;
    }

    public void setAge(Integer age) {
        if (age < 0) {
            throw new IllegalArgumentException(" age must be positive");

        } else {
            this.age = age;
        }
    }


    public void setId(Integer id) {
        if (id == null){
            throw new IllegalArgumentException("Id can't be null!");

        }

    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null){
            throw new IllegalArgumentException("Name cant be null");
        }
        if (!name.matches(".*\\s+.*")) {
            throw  new IllegalArgumentException("name needs to have a first name,  a space   and a last name");
        }

        this.name = name;


    }

    public Integer getAge() {
        return age;
    }

    public String getOccupation() {
        return occupation;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    @Override
    public boolean equals(Object personToCompare) {

        if (this == personToCompare) {
            return true;
        }

        if (!(personToCompare instanceof Person)) {
            return false;
        }

        Person otherPerson = (Person) personToCompare;

        return Objects.equals(this.name, otherPerson.name) &&
                Objects.equals(this.age, otherPerson.age) &&
                Objects.equals(this.occupation, otherPerson.occupation);
    }

    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", occupation='" + occupation + '\'' +
                '}';
    }
}
