// @members     Lurien Christel, Shoichi Hatano, Siqi Zhan

import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;
import java.util.ArrayList;

/**
 * This class represents the Activities where people can join.  
 *
 *
 * @histroy
 * YYYYMMDD     MAINTAINER  MAINTENANCE REASON
 * 20260530     Lurien      Creation
 * 20260609     Shoichi     Introduce Lambda and Stream + Add a new feature + Separate addContestant()
 */
public class Activity
{
    private String activityName; // it should never change after creation
    private ActivityManager manager;
    private String time;
    private String place;
    private int maxContestants;
    private HashSet<Person> contestants; //Change to HashSet
    
    /**
     * Constructs an Activity with the specified name, manager, capacity, time, and location.
     * Automatically adds this activity to the global storage list.
     * 
     * @param activityName the name of the activity (cannot be changed after creation)
     * @param manager the ActivityManager responsible for this activity
     * @param maxContestants the maximum number of participants allowed
     * @param time the time the activity takes place
     * @param place the location where the activity takes place
     */
    public Activity(String activityName, ActivityManager manager, int maxContestants, String time, String place) {
        this.activityName = activityName;
        this.manager = manager;
        this.place = place;
        this.time = time;
        this.maxContestants = maxContestants;
        this.contestants = new HashSet<>();
        Storage.allActivities.add(this);
    }
    
    /**
     * Gets the name of this activity.
     * 
     * @return the activity name
     */
    public String getActivitytName() {return this.activityName;}
    
    /**
     * Gets the manager of this activity.
     * 
     * @return the ActivityManager managing this activity
     */
    public ActivityManager getManager() {return this.manager;}
    
    /**
     * Gets all contestants currently registered for this activity.
     * 
     * @return a HashSet of all contestants
     */
    public HashSet<Person> getContestants() {return this.contestants;}
    
    /**
     * Gets the time when this activity takes place.
     * 
     * @return the activity time
     */
    public String getTime() {return this.time;}
    
    /**
     * Gets the location where this activity takes place.
     * 
     * @return the activity location
     */
    public String getPlace() {return this.place;}
    
    /**
     * Gets the maximum number of contestants allowed in this activity.
     * 
     * @return the maximum contestant capacity
     */
    public int getMaxContestants() {return this.maxContestants;}
    
    /**
     * Prints all contestants in this activity to the console.
     * 
     * @deprecated Use toString() or direct access to contestants instead
     */
    @Deprecated
    public void printContestants() {
        for (Person member : this.contestants) {
            System.out.println(member);
        }
    }
    
    /**
     * Adds a contestant to this activity if they are not already registered.
     * The HashSet automatically prevents duplicate registrations.
     * 
     * @param person the Person to add as a contestant
     */
    public void addContestant(Person person) {
        if (!this.contestants.add(person) && this.contestants.size() < this.maxContestants) {
            System.out.println("You are already registered!");
        }
    }
    
    /**
     * Overloaded method to add a contestant with a welcome message.
     * Adds a contestant to this activity with a welcome message.
     * Displays the welcome message with the contestant's first name if they were successfully added.
     * 
     * @param person the Person to add as a contestant
     * @param welcomeMessage the message to display when the person is successfully added
     */
    public void addContestant(Person person, String welcomeMessage) {
        if (!this.contestants.add(person) && this.contestants.size() < this.maxContestants) {
            System.out.println("You are already registered!");
        } else {
            System.out.println(welcomeMessage + " " + person.getFirstName());
        }
    }
    
    /**
     * Returns a list of all contestants sorted by age from oldest to youngest.
     * 
     * @return a List of Person objects sorted by age in descending order
     */
    public List<Person> sortedByAgeOldToYoung(){
        return contestants.stream()
            .sorted((s1,s2) -> s2.getAge() - s1.getAge())
            .toList();
    }
    
    /**
     * Returns a string representation of this activity including its name, manager, and all contestants.
     * 
     * @return a formatted string describing the activity and its participants
     */
    @Override
    public String toString() {
        String s = String.format("%s: Managed by %s %s and taken by ", this.activityName, this.manager.getFirstName(), this.manager.getLastName());
        for (Person member : this.contestants) {
            s = s + String.format("%s %s, ", member.getFirstName(), member.getLastName());
        }
        return s;
    }
}