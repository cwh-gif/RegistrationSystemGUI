package cong.GUI;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import cong.CRS.CRS;
import cong.USERS.Admin;

import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class AdminMenuGUI {

	private JFrame frame;
	private Admin admin;



	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AdminMenuGUI window = new AdminMenuGUI();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}



	public AdminMenuGUI() {
		initialize();
	}



	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 500, 400);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		JLabel lbl = new JLabel("Admin Menu");
		lbl.setFont(new Font("Tahoma", Font.BOLD, 16));
		lbl.setBounds(190, 20, 200, 30);
		frame.getContentPane().add(lbl);
		
		Admin admin = new Admin("Admin", "Admin001", "System", "Admin");


		JButton btnCreateACourse = new JButton("Create a Course");
		btnCreateACourse.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				admin.createCourse(CRS.courses);
			}
		});
		btnCreateACourse.setBounds(170, 70, 160, 30);
		frame.getContentPane().add(btnCreateACourse);


		
		JButton btnDeleteACourse = new JButton("Delete a Course");
		btnDeleteACourse.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				admin.deleteCourse(CRS.courses);
			}
		});
		btnDeleteACourse.setBounds(170, 110, 160, 30);
		frame.getContentPane().add(btnDeleteACourse);

		
		
		JButton btnEditACourse = new JButton("Edit a Course");
		btnEditACourse.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				admin.editCourse(CRS.courses);
			}
		});
		btnEditACourse.setBounds(170, 150, 160, 30);
		frame.getContentPane().add(btnEditACourse);



		
		JButton btnRegisterAStudent = new JButton("Register a Student");
		btnRegisterAStudent.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CRS.createStudentAccount();
			}
		});
		btnRegisterAStudent.setBounds(170, 190, 160, 30);
		frame.getContentPane().add(btnRegisterAStudent);


		
		JButton btnReports = new JButton("Reports");
		btnReports.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ReportMenuGUI window = new ReportMenuGUI();
		        window.getFrame().setVisible(true);
		        frame.dispose();
			}
		});
		btnReports.setBounds(170, 230, 160, 30);
		frame.getContentPane().add(btnReports);



		JButton btnLogout = new JButton("Logout");
		btnLogout.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {

		        CRS.saveAll();

		        JOptionPane.showMessageDialog(null, "Data saved. Logging out...");

		        CRSGUI window = new CRSGUI();
		        window.getFrame().setVisible(true);

		        frame.dispose();
		    }
		});
		btnLogout.setBounds(170, 270, 160, 30);
		frame.getContentPane().add(btnLogout);
	}

	public JFrame getFrame() {
		return frame;
	}
}
