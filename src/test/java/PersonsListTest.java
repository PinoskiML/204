import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PersonsListTest {

    @Test
    void testClone_person_duplicatePersonExceptId() {
        Person testPerson = new Person(69,"Test Jimmy J", 32,"Rider");
        Person testClonedPerson = PersonsList.clone(testPerson);

        // for humans
        System.out.println(testClonedPerson.getId() + " : " + testPerson.getId());
        System.out.println(testClonedPerson.getName() + " : " + testPerson.getName());
        System.out.println(testClonedPerson.getAge() + " : " + testPerson.getAge());
        System.out.println(testClonedPerson.getOccupation() + " : " + testPerson.getOccupation());


        /*assertTrue( testClonedPerson.getId() != testPerson.getId() &&
                testPerson.getName() == testClonedPerson.getName() &&
                testPerson.getName() == testClonedPerson.getName() &&
                testPerson.getOccupation() ==  testClonedPerson.getOccupation());*/


        assertNotEquals(testPerson.getId(), testClonedPerson.getId());
        assertEquals(testPerson.getName(), testClonedPerson.getName());
        assertEquals(testPerson.getAge(), testClonedPerson.getAge());
        assertEquals(testPerson.getOccupation(), testClonedPerson.getOccupation());
    }

}