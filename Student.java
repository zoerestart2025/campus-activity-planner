// @members     Lurien Christel, Shoichi Hatano, Siqi Zhan

/**
 * This class reprensents a Student wanting to join an activity.
 * 
 * 
 * @histroy
 * YYYYMMDD     MAINTAINER  MAINTENANCE REASON
 * 20260530     Lurien      Creation
 *
 */
public class Student extends Person
{
    /**
     * Constructs a Student with the specified personal information.
     * Automatically adds this student to the global storage list.
     * 
     * @param firstName the first name of the student
     * @param lastName the last name of the student
     * @param age the age of the student
     * @param password the password for authentication
     */
    public Student(String firstName, String lastName, int age, String password) {
        super(firstName, lastName, age, password);
        Storage.allStudents.add(this);
    }
    
    /**
     * Returns a string representation of this student including their ID and name.
     * 
     * @return a formatted string with student ID and name
     */
    @Override
    public String toString() {
        return "StudentId: '" + this.getId() + "', Name: '" + this.getFirstName() + " " + this.getLastName() + "'";
    }
}