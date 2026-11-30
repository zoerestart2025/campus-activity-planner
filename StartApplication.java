// @members     Lurien Christel, Shoichi Hatano, Siqi Zhan

import javafx.application.Application;

/**
 * This class acts as the entry to the actual application.
 *  
 *
 * @histroy
 * YYYYMMDD     MAINTAINER  MAINTENANCE REASON
 * 20260512     Lurien      Creation
 * 20260605     Lurien      Simplification and calling DisplayViaJavaFX
 * 
 */
public class StartApplication
{
    /**
     * Constructs a StartApplication object and immediately starts the application.
     */
    public StartApplication(){
        main();
    }
    
    /**
     * Initializes the application by loading test data if needed and starting the JavaFX login screen.
     * Creates default managers and students with sample activities if the storage is empty.
     */
    public void main(){
        if (Storage.allPeople.size() == 0) {
            new ActivityManager("Admin", "istration", -1, "123456789");
            // initializing starting test data
            Activity football = new Activity("Football", new ActivityManager("John", "Doe", 25, "987654321"), 14, "every second Wednesday at 13:00", "Football place");
            football.addContestant(new Student("Liam", "Smith", 19, "."));
            football.addContestant(new Student("Olivia", "Johnson", 22, "."));
            football.addContestant(new Student("Noah", "Williams", 18, "."));
            football.addContestant(new Student("Emma", "Brown", 25, "."));
            football.addContestant(new Student("Oliver", "Jones", 21, "."));
            football.addContestant(new Student("Shoichi", "Hatano", 20, "."));
            football.addContestant(new Student("Elijah", "Miller", 23, "."));
            football.addContestant(new Student("Charlotte", "Davis", 19, "."));
            football.addContestant(new Student("James", "Rodriguez", 26, "."));
            football.addContestant(new Student("Amelia", "Martinez", 24, "."));
            new Student("Lurien Nico", "Christel", 21, ".");
        }        
        // start JavaFXDisplay
        DisplayViaJavaFX screen = new DisplayViaJavaFX();
        screen.startLogIn();
    }
}