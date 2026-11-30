// @members     Lurien Christel, Shoichi Hatano, Siqi Zhan

import java.util.ArrayList;

/**
 * Static storage class that maintains global lists of all people, managers, students, and activities.
 * Provides utility methods to retrieve entities by their string representations.
 * 
 *
 * @histroy
 * YYYYMMDD     MAINTAINER  MAINTENANCE REASON
 * 20260612     Lurien      Creation
 * 
 */
public class Storage
{
    /** 
     * Static lists containing all Person objects in the system sorted by which subclass they belong to
     */
    public static ArrayList<Person> allPeople = new ArrayList<>();
    public static ArrayList<ActivityManager> allManagers = new ArrayList<>();
    public static ArrayList<Student> allStudents = new ArrayList<>();
    public static ArrayList<Activity> allActivities = new ArrayList<>();
    
    /**
     * Retrieves a Person from storage by matching their string representation.
     * 
     * @param s the string representation of the person to find
     * @return the Person object if found, null otherwise
     */
    public static Person getPersonFromString(String s) {
        for (Person person : Storage.allPeople) {
            if (s.equals(person.toString())){
                return person;
            }
        }
        return null;
    }
    
    /**
     * Retrieves an Activity from storage by matching its string representation.
     * 
     * @param s the string representation of the activity to find
     * @return the Activity object if found, null otherwise
     */
    public static Activity getActivityFromString(String s) {
        for (Activity activity : Storage.allActivities) {
            if (s.equals(activity.toString())){
                return activity;
            }
        }
        return null;
    }
}