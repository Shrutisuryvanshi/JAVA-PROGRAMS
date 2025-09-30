package Assignment4;



import java.awt.*;
import javax.swing.*;

public class LoginForm extends JFrame {
	JLabel userLabel,passLabel;
	JTextField userField;
	JPasswordField passField;
	JButton loginBtn,resetBtn;
	
	public LoginForm() {
		setTitle("Login Form");
		setLayout(new GridLayout(3,2,10,10)); // rows,cols,horizontal and vertical gap
		
		userLabel = new JLabel("username:");
		userField = new JTextField(15);
		add(userLabel);
		add(userField);
		
		passLabel = new JLabel("Password");
		passField = new JPasswordField(15);
		add(passLabel);
		add(passField);
		
		loginBtn = new JButton("Login");
		add(loginBtn);
		resetBtn = new JButton("Reset");
		add(resetBtn);
		
		setSize(300,150);
		setVisible(true);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new LoginForm();
	}

}