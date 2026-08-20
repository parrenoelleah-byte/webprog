import java.awt.*;
import javax.swing.*;
public class SimpleFrame {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Signup Form");
        frame.setSize(500,600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.getContentPane().setBackground(Color.BLACK);

        JLabel nameLabel = new JLabel("Full name:");
        nameLabel.setBounds(20,20,100,25);
        JTextField nameField = new JTextField();
        nameField.setBounds(120, 20, 180, 25);
        nameLabel.setForeground(Color.WHITE);
        nameField.setBackground(Color.BLACK);
        nameField.setForeground(Color.WHITE);

    JLabel emailLabel = new JLabel("Email: ");
	        emailLabel.setBounds(20,60,100,25);
	        JTextField emailField = new JTextField();
	        emailField.setBounds(120, 60, 180, 25);
	        emailLabel.setForeground(Color.WHITE);
	        emailField.setBackground(Color.BLACK);
	        emailField.setForeground(Color.WHITE);

	        JLabel passwordLabel = new JLabel("Password: ");
	        passwordLabel.setBounds(20,100,100,25);
	        JPasswordField passwordField = new JPasswordField();
	        passwordField.setBounds(120, 100, 180, 25);
	        passwordLabel.setForeground(Color.WHITE);
	        passwordField.setBackground(Color.BLACK);
	        passwordField.setForeground(Color.WHITE);

	        JLabel confirmPasswordLabel = new JLabel("Confirm Pass: ");
	        confirmPasswordLabel.setBounds(20,140,100,25);

             JPasswordField confirmPasswordField = new JPasswordField();
		     confirmPasswordField.setBounds(120, 140, 180, 25);
		     confirmPasswordLabel.setForeground(Color.WHITE);
		     confirmPasswordField.setBackground(Color.BLACK);
		     confirmPasswordField.setForeground(Color.WHITE);

		    JLabel dobLabel = new JLabel("MM/DD/YYYY: ");
		     dobLabel.setBounds(20,180,100,25);
		     JComboBox<String> month = new JComboBox<>(new String[]{"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"});
		     month.setBounds(120, 180, 100, 25);
		     JComboBox<String> day = new JComboBox<>(new String[]{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18","19","20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31",});
		     day.setBounds(220, 180, 40, 25);

		      JComboBox<String> year = new JComboBox<>(new String[]{"2000", "2001", "2002", "2003", "2004", "2005", "2006", "2007", "2008", "2009", "2010", "2011"});
			  year.setBounds(260, 180, 65, 25);
			  dobLabel.setForeground(Color.WHITE);
			  month.setBackground(Color.BLACK);
			  month.setForeground(Color.WHITE);
			  day.setBackground(Color.BLACK);
			  day.setForeground(Color.WHITE);
			   year.setBackground(Color.BLACK);
		      year.setForeground(Color.WHITE);

	          JLabel numberLabel = new JLabel("Phone Number: ");
	          numberLabel.setBounds(20,220,100,25);
	          JTextField numField = new JTextField();
	          numField.setBounds(120, 220, 180, 25);
	          numField.setToolTipText(": (XXX) XXX-XXXX (e.g., (123) 456-7890) Format");
	          numberLabel.setForeground(Color.WHITE);
              numField.setBackground(Color.BLACK);

              numField.setForeground(Color.WHITE);

			  JLabel genderLabel = new JLabel("Gender");
			  genderLabel.setBounds(20, 260, 100, 25);
			  genderLabel.setForeground(Color.WHITE);

			  JRadioButton maleRadio = new JRadioButton("Male");
			  maleRadio.setBounds(120, 260, 70, 25);
			  maleRadio.setBackground(Color.BLACK);
			  maleRadio.setForeground(Color.WHITE);

              JRadioButton femaleRadio = new JRadioButton("Female");       femaleRadio.setBounds(190, 260, 70, 25);
	          femaleRadio.setBackground(Color.BLACK);
	          femaleRadio.setForeground(Color.WHITE);

	          JRadioButton otherRadio = new JRadioButton("Other");
	          otherRadio.setBounds(260, 260, 70, 25);
	          otherRadio.setBackground(Color.BLACK);
	          otherRadio.setForeground(Color.WHITE);

	          ButtonGroup genderGroup = new ButtonGroup();
			  genderGroup.add(maleRadio);
			  genderGroup.add(femaleRadio);
			  genderGroup.add(otherRadio);

			  JLabel addressLabel = new JLabel("Address: ");
			  addressLabel.setBounds(20,300,100,25);

			 JTextField addressField = new JTextField();
		      addressField.setBounds(120, 300, 180, 25);
			  addressField.setToolTipText("Street Address, Apartment/Suite/Unit (if applicable), City, State/Province, Zip/Postal\r\n Code, Country.");
			  addressLabel.setForeground(Color.WHITE);
			  addressField.setBackground(Color.BLACK);
			  addressField.setForeground(Color.WHITE);
			  JLabel pcmJLabel = new JLabel("Contact: ");
			  pcmJLabel.setBounds(20, 340, 100, 25);

		  }
	 }



