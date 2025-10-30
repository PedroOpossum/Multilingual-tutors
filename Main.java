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


 
class MainMenu //Mason Morales
{
    public void displayMainMenu()
    {
        JFrame frame = new JFrame("Multilingual Tutors");
        JPanel panel = new JPanel();

        //Sets the Icon for the Application
        Image icon = new ImageIcon(Main.class.getResource("Logo.png")).getImage();
        frame.setIconImage(icon); 
        
        //Sets the Dimensions and Layout
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(Box.createRigidArea(new Dimension(0,200)));

        //Changes background Color
        panel.setBackground(Color.decode("#f0d184")); 

        //Adds Logo Image to the Menu
        JLabel imageLabel = new JLabel(new ImageIcon("Logo.png"));
        imageLabel.setAlignmentX(JLabel.CENTER_ALIGNMENT);


        //Buttons for Login and Sign Up
        JButton loginButton = new JButton("Login");
        JButton signUpButton = new JButton("Sign Up");

        //Changes Sizes
        Dimension buttonSize = new Dimension(500, 60);
        loginButton.setMaximumSize(buttonSize);
        signUpButton.setMaximumSize(buttonSize);
        
        //Center Buttons Horizontally
        loginButton.setAlignmentX(JButton.CENTER_ALIGNMENT);
        signUpButton.setAlignmentX(JButton.CENTER_ALIGNMENT);

        //Change Font Size
        loginButton.setFont(new Font("Arial", Font.BOLD, 30));
        signUpButton.setFont(new Font("Arial", Font.BOLD, 30));

       
        //Adding everything to the Frame
        panel.add(imageLabel);
        panel.add(Box.createVerticalStrut(100)); 
        panel.add(loginButton);
        panel.add(Box.createVerticalStrut(75)); 
        panel.add(signUpButton);
        frame.add(panel);


        // Full screen and makes it visible
        frame.setExtendedState(Frame.MAXIMIZED_BOTH);
        frame.setVisible(true);
     
        // Close operation
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
    }


    public void displaySignUpMenu()

    {
        JFrame signUpFrame = new JFrame("Sign Up");
        JPanel signUpPanel = new JPanel();
        signUpPanel.setBackground(Color.decode("#f0d184"));

        JRadioButton tutorYesButton = new JRadioButton("Yes");
        JRadioButton tutorNoButton = new JRadioButton("No");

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