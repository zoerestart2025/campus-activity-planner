// @members     Lurien Christel, Shoichi Hatano, Siqi Zhan


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/**
 * This class is for JUnit Test.
 * 
 * 
 * @histroy
 * YYYYMMDD     MAINTAINER  MAINTENANCE REASON
 * 20260610     Siqi        Automated test needed
 */
public class ActivityTest
{
    /**
     * Tests that a contestant can be successfully added to an activity.
     * Verifies that the contestant list size increases and contains the added student.
     */
    @Test
    public void testAddContestant() {
        // Arrange: Set up the data
        ActivityManager theBigBoss = new ActivityManager("Boss", "Man", 40, ".");
        Activity tennis = new Activity("Tennis", theBigBoss, 15, "Every Monday and Thursday 2pm", "In court");
        Student student = new Student("Liam", "Smith", 19, ".");

        // Act: Perform the action
        tennis.addContestant(student);

        // Assert: Check if it worked
        assertEquals(1, tennis.getContestants().size(), "Contestant list should have 1 person.");
        assertTrue(tennis.getContestants().contains(student), "The student should be in the activity.");
    }
    
    /**
     * Tests that duplicate contestant registrations are prevented.
     * Verifies that attempting to add the same contestant twice does not increase the list size due to HashSet behavior.
     */
    @Test
    public void testPreventDuplicates() {
        ActivityManager theBigBoss = new ActivityManager("Boss", "Man", 40, ".");
        Activity tennis = new Activity("Tennis", theBigBoss, 15, "Every Monday and Thursday 2pm", "In court");
        Student student = new Student("Liam", "Smith", 19, ".");

        tennis.addContestant(student);
        tennis.addContestant(student); // Try to add the exact same student again

        // Because of the HashSet, size should still be 1
        assertEquals(1, tennis.getContestants().size(), "Duplicates should not be added.");
    }
}