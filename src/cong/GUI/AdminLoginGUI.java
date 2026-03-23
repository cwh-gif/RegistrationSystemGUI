package cong.GUI;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

import cong.CRS.CRS;
import cong.USERS.Admin;

import javax.swing.JPasswordField;
import javax.swing.JButton;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class AdminLoginGUI {

	private JFrame frame;
	private JTextField txtUser;
	private JPasswordField txtPass;


	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AdminLoginGUI window = new AdminLoginGUI();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}


	public AdminLoginGUI() {
		initialize();
	}



	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 420, 260);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		JLabel lblTitle = new JLabel("Admin Login");
		lblTitle.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblTitle.setBounds(150, 20, 150, 30);
		frame.getContentPane().add(lblTitle);

		JLabel lblUser = new JLabel("Username:");
		lblUser.setBounds(60, 70, 100, 20);
		frame.getContentPane().add(lblUser);

		txtUser = new JTextField();
		txtUser.setBounds(150, 70, 180, 22);
		frame.getContentPane().add(txtUser);

		JLabel lblPass = new JLabel("Password:");
		lblPass.setBounds(60, 110, 100, 20);
		frame.getContentPane().add(lblPass);

		txtPass = new JPasswordField();
		txtPass.setBounds(150, 110, 180, 22);
		frame.getContentPane().add(txtPass);

		JButton btnLogin = new JButton("Login");
		btnLogin.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        String u = txtUser.getText();
		        String p = new String(txtPass.getPassword());

		        if (u.equals("Admin") && p.equals("Admin001")) {
		            AdminMenuGUI window = new AdminMenuGUI();
		            window.getFrame().setVisible(true);
		            frame.dispose();
		        } else {
		            JOptionPane.showMessageDialog(frame, "Invalid admin username or password.");
		        }
		    }
		});

		btnLogin.setBounds(60, 160, 120, 30);
		frame.getContentPane().add(btnLogin);

		JButton btnBack = new JButton("Back");
		btnBack.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CRSGUI window = new CRSGUI();
				window.getFrame().setVisible(true);
				frame.dispose();
			}
		});
		btnBack.setBounds(210, 160, 120, 30);
		frame.getContentPane().add(btnBack);
	}

	public JFrame getFrame() {
		return frame;
	}
}
