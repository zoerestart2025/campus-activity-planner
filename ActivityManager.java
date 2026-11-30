// @members     Lurien Christel, Shoichi Hatano, Siqi Zhan

/**
 * This class represents the Managers of specific activities.
 * 
 *
 * @histroy
 * YYYYMMDD     MAINTAINER  MAINTENANCE REASON
 * 20260530     Lurien      Creation
 * 
 */
public class ActivityManager extends Person
{
    /**
     * Constructs an ActivityManager with the specified personal information.
     * Automatically adds this manager to the global storage list.
     * 
     * @param firstName the first name of the manager
     * @param lastName the last name of the manager
     * @param age the age of the manager
     * @param password the password for authentication
     */
    public ActivityManager(String firstName, String lastName, int age, String password) {
        super(firstName, lastName, age, password);
        Storage.allManagers.add(this);
    }
    
    /**
     * Returns a string representation of this manager including their ID and name.
     * 
     * @return a formatted string with manager ID and name
     */
    @Override
    public String toString() {
        return "ManagerId: '" + this.getId() + "', Name: '" + this.getFirstName() + " " + this.getLastName() + "'";
    }
}