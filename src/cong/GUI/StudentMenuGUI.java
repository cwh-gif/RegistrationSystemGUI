package cong.GUI;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import cong.CRS.CRS;
import cong.USERS.Student;

import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class StudentMenuGUI {

	private JFrame frame;
	private Student student;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					StudentMenuGUI window = new StudentMenuGUI(null);
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public StudentMenuGUI(Student s) {
		this.student = s;
		initialize();
	}

	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 500, 400);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		JLabel lbl = new JLabel("Student Menu");
		lbl.setBounds(180, 20, 200, 30);
		frame.getContentPane().add(lbl);


		
		JButton btnViewCourses = new JButton("View All Courses");
		btnViewCourses.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				student.viewAllCourses(CRS.courses);
			}
		});
		btnViewCourses.setBounds(170, 70, 160, 30);
		frame.getContentPane().add(btnViewCourses);



		JButton btnViewNotFull = new JButton("View Not Full Courses");
		btnViewNotFull.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				student.viewNotFullCourses(CRS.courses);
			}
		});
		btnViewNotFull.setBounds(170, 110, 160, 30);
		frame.getContentPane().add(btnViewNotFull);



		
		JButton btnRegister = new JButton("Register");
		btnRegister.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				student.registerToCourse(CRS.courses);
			}
		});
		btnRegister.setBounds(170, 150, 160, 30);
		frame.getContentPane().add(btnRegister);



		JButton btnWithdraw = new JButton("Withdraw");
		btnWithdraw.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				student.withdrawFromCourse(CRS.courses);
			}
		});
		btnWithdraw.setBounds(170, 190, 160, 30);
		frame.getContentPane().add(btnWithdraw);



		JButton btnMyCourses = new JButton("My Courses");
		btnMyCourses.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				student.viewMyCourses(CRS.courses);
			}
		});
		btnMyCourses.setBounds(170, 230, 160, 30);
		frame.getContentPane().add(btnMyCourses);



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
