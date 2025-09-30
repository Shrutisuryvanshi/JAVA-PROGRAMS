package Assignment4;


import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class JCdemo extends JFrame implements ItemListener {
	
	JTextField jtf;
	JCheckBox jcb1,jcb2;
	
	public JCdemo() {
		
		setLayout(new FlowLayout());
		jcb1 = new JCheckBox("Swing Demos");
		jcb1.addItemListener(this);
		add(jcb1);
		
		jcb2 = new JCheckBox("Java Demos");
		jcb2.addItemListener(this);
		add(jcb2);
		
		jtf = new JTextField(35);
		add(jtf);
		setSize(200,200);
		setVisible(true);	
	}
	public void itemStateChanged(ItemEvent ie) {
		String text = " "; 
		if(jcb1.isSelected());
		text = text+ jcb1.getText() + "";
		if(jcb2.isSelected());
		text = text+ jcb2.getText() + "";
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new JCdemo();
	}

}