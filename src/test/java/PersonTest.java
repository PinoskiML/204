import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PersonTest {
    @Test
    public void testSetAge_negativeNumber_Exception() {
        Person testPerson = new Person(69,"Test Jimmy J", 32,"Rider");

       IllegalArgumentException negativeAge = assertThrows(
               IllegalArgumentException.class, ()-> testPerson.setAge(-1),  "Expected exception for negative number but its not");

    }


    @Test
    public void testNameFormat_nameWithoutSpace_Exception(){
        Person testPersonX = new Person(99,"Karl Karlson",66,"mourner");

        IllegalArgumentException noSpaceInName = assertThrows(
        IllegalArgumentException.class, ()-> testPersonX.setName("KarlKarlson"), "Needs a space between name and last name");
    }



}