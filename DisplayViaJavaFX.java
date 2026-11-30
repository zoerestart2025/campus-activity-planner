// @members     Lurien Christel, Shoichi Hatano, Siqi Zhan

import javafx.application.Application;
import javafx.scene.control.Button;
import javafx.event.EventHandler;
import javafx.event.ActionEvent;
import javafx.stage.Stage;
import javafx.scene.layout.StackPane;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import java.io.FileInputStream;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.control.CheckBox;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.control.DialogPane;
import javafx.scene.layout.GridPane;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ScrollPane;
import javafx.scene.input.MouseEvent;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.scene.control.ListView;
import javafx.collections.ObservableList;
import javafx.scene.control.SelectionMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This class displays the GUI via JavaFX.
 * 
 *
 * @histroy
 * YYYYMMDD     MAINTAINER  MAINTENANCE REASON
 * 20260605     Lurien      Creation
 * 
 */
public class DisplayViaJavaFX extends Application {
    public static String applicationTitle = "Campus Event Manager Application";
    static Pane root = null;
    private boolean isManager = false;
    private Person p = null;
    private boolean orderedByAge = false;

    // windows and screens

    /**
     * Displays the login window where users can enter their ID and password to authenticate.
     * Routes to either the manager or student main menu based on user type.
     */
    public void startLogIn() {
        Stage stage = new Stage();

        Label idLabel = new Label("Identification:");
        Label passwordLabel = new Label("Password:");
        TextField idField = new TextField();
        TextField passwordField = new TextField();

        Button btn = new Button();
        btn.setText("Save");
        btn.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent event) {
                    p = null;
                    for (Person person : Storage.allPeople) {
                        if (person.getId() == Integer.parseInt(idField.getText())) {
                            p = person;
                        }
                    }

                    if (p == null || !p.checkPassword(passwordField.getText())) {return;}

                    stage.close();
                    if (p instanceof ActivityManager) {
                        isManager = true;
                        startManagerMain();
                    } else {
                        startStudentMain();
                    }
                }
            });

        root = new VBox();
        root.getChildren().addAll(idLabel, idField, passwordLabel, passwordField, btn);

        Scene scene = new Scene(root, 300, 250);

        stage.setTitle(applicationTitle);
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Displays the person creation window where new users can register as either students or managers.
     * Saves the new person to storage and returns to the appropriate main menu.
     */
    public void startPersonCreation() {
        Stage stage = new Stage();

        Label firstNameLabel = new Label("First Name: ");
        Label lastNameLabel = new Label("Last Name: ");
        Label ageLabel = new Label("Age: ");
        TextField firstNameField = new TextField();
        TextField lastNameField = new TextField();
        TextField ageField = new TextField();
        Label passwdLabel = new Label("Password: ");
        TextField passwdField = new TextField();
        CheckBox managerBox = new CheckBox("Is Manager");
        Button btn = new Button();
        btn.setText("Save");
        btn.setOnAction(new EventHandler<ActionEvent>() {

                @Override
                public void handle(ActionEvent event) {
                    int ageInt = Integer.parseInt(ageField.getText());
                    if (managerBox.isSelected()) {
                        new ActivityManager(firstNameField.getText(), lastNameField.getText(), ageInt, passwdField.getText());
                    } else {
                        new Student(firstNameField.getText(), lastNameField.getText(), ageInt, passwdField.getText());
                    }
                    stage.close();
                    if (isManager) {startManagerMain();} else {startStudentMain();}
                }
            });

        root = new VBox();
        Button backbtn = new Button("Back");
        backbtn.setOnAction(new EventHandler<ActionEvent>() {

                @Override
                public void handle(ActionEvent event) {
                    stage.close();
                    startManagerMain();
                }
            });
        root.getChildren().addAll(firstNameLabel, firstNameField, lastNameLabel, lastNameField, ageLabel, ageField, passwdLabel, passwdField, managerBox, btn, backbtn);

        Scene scene = new Scene(root, 300, 250);

        stage.setTitle(applicationTitle);
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Displays the activity creation window where managers can create new activities.
     * Allows selection of a manager, setting activity details, and pre-registering contestants.
     */
    public void startActivityCreation() {
        Stage stage = new Stage();
        Label titleLabel = new Label("Title: ");
        TextField titleField = new TextField();
        Label managerLabel = new Label("Manager: ");
        ChoiceBox managerSelection = new ChoiceBox();
        for (ActivityManager manager : Storage.allManagers) {
            managerSelection.getItems().add(manager.toString());
        }
        
        Label maxPeopleLabel = new Label("Maximum Participants: ");
        TextField maxPeopleField = new TextField();
        
        Label timeLabel = new Label("Time: ");
        TextField timeField = new TextField();
        Label placeLabel = new Label("Place: ");
        TextField placeField = new TextField();
        
        ListView<Person> personList = new ListView<>();
        personList.getItems().addAll(Storage.allPeople);
        personList.getSelectionModel().setSelectionMode(
            SelectionMode.MULTIPLE
        );
        
        Button btn = new Button("Save");
        btn.setOnAction(new EventHandler<ActionEvent>() {

                @Override
                public void handle(ActionEvent event) {
                    String selectionValue = (String) managerSelection.getValue();
                    ActivityManager manager = (ActivityManager) Storage.getPersonFromString(selectionValue);
                    Activity a = new Activity(titleField.getText(), manager, Integer.parseInt(maxPeopleField.getText()), timeField.getText(), placeField.getText());
                    for(Person p : personList.getSelectionModel().getSelectedItems()) {
                        a.addContestant(p);
                    }
                    stage.close();
                    if (isManager) {startManagerMain();} else {startStudentMain();}
                }
            });

        root = new VBox();
        Button backbtn = new Button("Back");
        backbtn.setOnAction(new EventHandler<ActionEvent>() {

                @Override
                public void handle(ActionEvent event) {
                    stage.close();
                    if (isManager) {startManagerMain();} else {startStudentMain();}
                }
            });
        root.getChildren().addAll(titleLabel, titleField, managerLabel, managerSelection, maxPeopleLabel, maxPeopleField, timeLabel, timeField, placeLabel, placeField, new Label("Contestants:"), personList, btn, backbtn);

        Scene scene = new Scene(root, 300, 800);

        stage.setTitle(applicationTitle);
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Displays the main menu for managers with options to create people, create activities, or browse activities.
     */
    public void startManagerMain() {
        Stage stage = new Stage();

        Label title = new Label(applicationTitle);
        Button personCreationButton = new Button("Create new Person");
        personCreationButton.setOnAction(new EventHandler<ActionEvent>() {

                @Override
                public void handle(ActionEvent event) {
                    stage.close();
                    startPersonCreation();
                }
            });
        Button activityCreationButton = new Button("Create new Activity");
        activityCreationButton.setOnAction(new EventHandler<ActionEvent>() {

                @Override
                public void handle(ActionEvent event) {
                    stage.close();
                    startActivityCreation();
                }
            });

        Button browseAcivities = new Button("Browse Activities");
        browseAcivities.setOnAction(new EventHandler<ActionEvent>() {

                @Override
                public void handle(ActionEvent event) {
                    stage.close();
                    startStudentMain();
                }
            });

        root = new VBox();
        root.getChildren().addAll(title, personCreationButton, activityCreationButton, browseAcivities);
        Scene scene = new Scene(root, 300, 250);

        stage.setTitle(applicationTitle);
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Displays the main menu for students showing available activities and those they are enrolled in.
     * Managers can also access this view to browse activities.
     */
    public void startStudentMain() {
        Stage stage = new Stage();
        root = new VBox(5);

        for (Activity activity : Storage.allActivities) {
            Label l = new Label(activity.getActivitytName());
            l.addEventHandler(MouseEvent.MOUSE_CLICKED, new EventHandler<MouseEvent>() {
                    public void handle(MouseEvent event) {
                        stage.close();
                        startInspectActivity(activity);
                    }
                });
            root.getChildren().add(l);
        }
        root.getChildren().add(new Label("\nYou are enrolled in:"));
        for (Activity activity : Storage.allActivities) {
            if (activity.toString().indexOf(p.getFirstName() + " " +  p.getLastName()) >= 0) { // if enrolled
                Label l = new Label(activity.getActivitytName());
                l.addEventHandler(MouseEvent.MOUSE_CLICKED, new EventHandler<MouseEvent>() {
                        public void handle(MouseEvent event) {
                            stage.close();
                            startInspectActivity(activity);
                        }
                    });
                root.getChildren().add(l);
            }
        }

        if(isManager) {
            Button b = new Button("Back");
            b.setOnAction(new EventHandler<ActionEvent>() {

                    @Override
                    public void handle(ActionEvent event) {
                        stage.close();
                        startManagerMain();
                    }
                });
            root.getChildren().add(b);
        }

        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);

        Scene scene = new Scene(scrollPane, 300, 200);

        stage.setTitle(applicationTitle);
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Displays detailed information about a specific activity including contestants, time, location, and capacity.
     * Allows users to enroll and managers to add additional contestants.
     * Includes functionality to sort contestants by age (ascending).
     * 
     * @param activity the Activity to display and interact with
     */
    public void startInspectActivity(Activity activity) {
        Stage stage = new Stage();

        Image image = new Image("file:image.jpg");
        ImageView imageView = new ImageView(image);
        String labelstring = String.format("Activity: %s\nManaged by: %s %s\nLocation: %s\nTime: %s\nBooked Places: %d / %d",
            activity.getActivitytName(), activity.getManager().getFirstName(), activity.getManager().getLastName(), activity.getPlace(), activity.getTime(), activity.getContestants().size(), activity.getMaxContestants());
        Label l = new Label(labelstring);

        Button enrollbtn = new Button("Enroll me");
        enrollbtn.setOnAction(new EventHandler<ActionEvent>() {

                @Override
                public void handle(ActionEvent event) {
                    activity.addContestant(p);
                    stage.close();
                    if (isManager) {startManagerMain();} else {startStudentMain();}
                }
            });

        Button backbtn = new Button("Back");
        backbtn.setOnAction(new EventHandler<ActionEvent>() {

                @Override
                public void handle(ActionEvent event) {
                    stage.close();
                    if (isManager) {startManagerMain();} else {startStudentMain();}
                }
            });
        VBox ContestantList = new VBox(5);
        for (Person p : activity.getContestants()) {
            Label lab = new Label(p.getFirstName() + " " + p.getLastName() + " (" + p.getAge() + ")");
            ContestantList.getChildren().add(lab);
        }
        this.orderedByAge = false;
        
        Button sortButton = new Button("Toggle Sorting by Age");
        sortButton.setOnAction(e -> {
            ContestantList.getChildren().clear();
            this.orderedByAge = !this.orderedByAge;
            
            if (orderedByAge){
                List<Person> NewList = new ArrayList<Person>(activity.sortedByAgeOldToYoung());
                Collections.reverse(NewList);
                for(Person p : NewList) {
                    Label lab = new Label(p.getFirstName() + " " + p.getLastName() + " (" + p.getAge() + ")");
                    ContestantList.getChildren().add(lab);
                }
            }
            
            else {
                for (Person p : activity.getContestants()) {
                    Label lab = new Label(p.getFirstName() + " " + p.getLastName() + " (" + p.getAge() + ")");
                    ContestantList.getChildren().add(lab);
                }
            }
            
        });
        
        root = new VBox(5);
        root.getChildren().addAll(imageView, l, enrollbtn, new Label("Contestants:"), ContestantList, sortButton, backbtn);

        if (isManager) {
            ListView<Person> personList = new ListView<>();
            personList.getItems().addAll(Storage.allPeople);
            personList.getSelectionModel().setSelectionMode(
                SelectionMode.MULTIPLE
            );

            Button saveButton = new Button("Save");

            saveButton.setOnAction(e -> {
                        for(Person p :
                        personList.getSelectionModel().getSelectedItems()) {
                            activity.addContestant(p);
                            stage.close();
                            startManagerMain();
                        }
                });

            root.getChildren().addAll(new Label("Select people to add:"), personList, saveButton);
        }

        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);

        Scene scene = new Scene(scrollPane, 800, 700);

        stage.setTitle(applicationTitle);
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Deprecated start method from Application class.
     * This method should NOT be called as it will break the application.
     * Use StartApplication to properly initialize the GUI instead.
     * 
     * @param primaryStage the primary stage (unused)
     * @deprecated Do not use - will break the application :c
     */
    @Deprecated
    @Override
    public void start(Stage primaryStage) {}
}