import java.util.*;
import java.io.*;
import javax.swing.*;
import java.awt.*;

public class Main 
{
    public static void main(String args[])
    {
    
        MainMenu menu = new MainMenu();
        menu.displayMainMenu();

    }
    
}


class MainMenu {

    private JFrame frame;
    private JPanel mainPanel;
    private CardLayout cardLayout;

    public void displayMainMenu() {

        //Seting up the main frame
        frame = new JFrame("Multilingual Tutors");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setExtendedState(Frame.MAXIMIZED_BOTH);

        Image icon = new ImageIcon(Main.class.getResource("Logo.png")).getImage();
        frame.setIconImage(icon);

        //Layout manager to switch between panels
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        //Create both panels
        JPanel mainMenuPanel = displayMainMenuPanel();
        JPanel loginPanel = displayLoginPanel();
        JPanel signUpPanel = displaySignUpPanel();


        // Add both panels to the card layout container
        mainPanel.add(mainMenuPanel, "Main Menu");
        mainPanel.add(loginPanel, "Login");
        mainPanel.add(signUpPanel, "Sign up");


        frame.add(mainPanel);
        frame.setVisible(true);
    }

    private JPanel displayMainMenuPanel() {

        //Creating main menu panel
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.decode("#f0d184"));
        panel.add(Box.createRigidArea(new Dimension(0, 200)));

        //Adding logo
        JLabel logo = new JLabel(new ImageIcon("Logo.png"));
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Creating buttons
        JButton loginButton = new JButton("Login");
        JButton signUpButton = new JButton("Sign Up");

        //Setting button properties
        Dimension buttonSize = new Dimension(500, 60);
        loginButton.setMaximumSize(buttonSize);
        signUpButton.setMaximumSize(buttonSize);

        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        signUpButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        loginButton.setFont(new Font("Arial", Font.BOLD, 30));
        signUpButton.setFont(new Font("Arial", Font.BOLD, 30));

        // Switch panels on click
        loginButton.addActionListener(e -> cardLayout.show(mainPanel, "Login"));
        signUpButton.addActionListener(e -> cardLayout.show(mainPanel, "Sign up"));

        // Add components
        panel.add(logo);
        panel.add(Box.createVerticalStrut(100));
        panel.add(loginButton);
        panel.add(Box.createVerticalStrut(75));
        panel.add(signUpButton);

        return panel;
    }

    private JPanel displayLoginPanel() {

        //Creating login panel
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.decode("#f0d184"));
        panel.add(Box.createRigidArea(new Dimension(0, 100)));

        // Title
        JLabel title = new JLabel("Login");
        title.setFont(new Font("Arial", Font.BOLD, 40));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        
        //Text fields for username and password
        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();
        usernameField.setMaximumSize(new Dimension(400, 40));
        passwordField.setMaximumSize(new Dimension(400, 40));
        
        //Button to submit 
        JButton submit = new JButton("Login");
        submit.setFont(new Font("Arial", Font.BOLD, 25));
        submit.setAlignmentX(Component.CENTER_ALIGNMENT);
        submit.setMaximumSize(new Dimension(300, 50));

        //Button to go back to main menu
        JButton backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.BOLD, 25));
        backButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        backButton.setMaximumSize(new Dimension(300, 50));

        // Go back to main menu
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "Main Menu"));

        panel.add(title);
        panel.add(Box.createVerticalStrut(50));
        panel.add(usernameField);
        panel.add(Box.createVerticalStrut(20));
        panel.add(passwordField);
        panel.add(Box.createVerticalStrut(100));
        panel.add(submit);
        panel.add(Box.createVerticalStrut(20));
        panel.add(backButton);

        return panel;
    }

    private JPanel displaySignUpPanel() {

        //Creating sign up panel
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.decode("#f0d184"));
        panel.add(Box.createRigidArea(new Dimension(0, 100)));

        // Title
        JLabel title = new JLabel("Sign Up");
        title.setFont(new Font("Arial", Font.BOLD, 40));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        
        //Text fields for username and password
        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();
        usernameField.setMaximumSize(new Dimension(400, 40));
        passwordField.setMaximumSize(new Dimension(400, 40));
        
        // Radio buttons for tutor selection
        JRadioButton tutorYesButton = new JRadioButton("Tutor");
        JRadioButton tutorNoButton = new JRadioButton("Student");
        ButtonGroup tutorOption = new ButtonGroup();
        tutorOption.add(tutorYesButton);
        tutorOption.add(tutorNoButton);

        //Button to submit 
        JButton submit = new JButton("Submit");
        submit.setFont(new Font("Arial", Font.BOLD, 25));
        submit.setAlignmentX(Component.CENTER_ALIGNMENT);
        submit.setMaximumSize(new Dimension(300, 50));

        //Button to go back to main menu
        JButton backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.BOLD, 25));
        backButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        backButton.setMaximumSize(new Dimension(300, 50));

        // Go back to main menu
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "Main Menu"));

        panel.add(title);
        panel.add(Box.createVerticalStrut(50));
        panel.add(usernameField);
        panel.add(Box.createVerticalStrut(20));
        panel.add(passwordField);
        panel.add(Box.createVerticalStrut(100));
        panel.add(submit);
        panel.add(Box.createVerticalStrut(20));
        panel.add(backButton);

        return panel;
    }
}



//Mason Morales
class SignLoginSystem
{
    private Map<String, String> userDatabase;

    public void SignLogin() {
        userDatabase = new HashMap<>();
    }

    public boolean signUp(String username, String password) {
        if (userDatabase.containsKey(username)) {
            return false; // Username already exists
        }
        userDatabase.put(username, password);
        return true; // Sign-up successful
    }

    public boolean login(String username, String password) {
        if (!userDatabase.containsKey(username)) {
            return false; // Username does not exist
        }
        return userDatabase.get(username).equals(password); // Check password
    }
}

class tutorPage
{
    public void displayTutorPage()
    {

    }

}

class studentPage
{

    public void displayStudentPage()
    {

    }
}