// @members     Lurien Christel, Shoichi Hatano, Siqi Zhan


import java.util.ArrayList;
import java.util.Objects;

/**
 * This abstarct class is used to demonstrate Abstarction,
 * Inheritance and Polymorphism.
 * 
 * 
 * @histroy
 * YYYYMMDD     MAINTAINER  MAINTENANCE REASON
 * 20260530     Lurien      Creation
 * 20260605     Lurien      Add static ArrayList<Person> allPeople
 * 20260609     Shoichi     Add private int age and a getter + Add HashCode and equals()
 * 20260610     Siqi        Change private into protected for String firstName and lastName
 * 
 */
public abstract class Person
{
    private static int lid = 0;
    
    private final int id;
    protected String firstName; // subclasses like student can access directly
    protected String lastName;
    protected int age;
    private final String password; // password shall never be shared
    
    /**
     * Constructs a Person with the specified personal information.
     * Automatically assigns a unique ID and adds this person to the global storage list.
     * 
     * @param firstName the first name of the person
     * @param lastName the last name of the person
     * @param age the age of the person
     * @param password the password for authentication
     */
    public Person(String firstName, String lastName, int age, String password) {
        // set own attributes
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.id = Person.lid;
        this.password = password;
        
        //update static attributes
        Person.lid++;
        Storage.allPeople.add(this);
    }
    
    /**
     * Gets the unique ID of this person.
     * 
     * @return the person's ID
     */
    public int getId() {return this.id;}
    
    /**
     * Gets the first name of this person.
     * 
     * @return the person's first name
     */
    public String getFirstName() {return this.firstName;}
    
    /**
     * Gets the last name of this person.
     * 
     * @return the person's last name
     */
    public String getLastName() {return this.lastName;}
    
    /**
     * Gets the age of this person.
     * 
     * @return the person's age
     */
    public int getAge() {return this.age;}
    
    /**
     * Checks if the provided password matches this person's password.
     * 
     * @param password the password to verify
     * @return true if the password is correct, false otherwise
     */
    public boolean checkPassword(String password) {
        return this.password.equals(password);
    }
    
    /**
     * Returns a string representation of this person including ID, name, and age.
     * 
     * @return a formatted string with person details
     */
    @Override
    public String toString() { 
        return String.format("ID: %d | Name: %s %s | Age: %d", this.id, this.firstName, this.lastName, this.age);
    } 
    
    /**
     * Checks if this person is equal to another object based on their hash code.
     * This method is used by HashSet to identify duplicates.
     * 
     * @param o the object to compare with
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object o){
        
        if (this == o) {return true;}
    
        if (!(o instanceof Person)) {return false;}
    
        Person p = (Person) o;
        return this.hashCode() == p.hashCode();
    }
    
    /**
     * Generates a unique hash code for this person based on their first name, last name, and age.
     * This hash code is used by HashSet to efficiently identify and prevent duplicates.
     * 
     * @return the hash code for this person
     */
    @Override
    public int hashCode(){
        return Objects.hash(firstName, lastName, age);
    }
}