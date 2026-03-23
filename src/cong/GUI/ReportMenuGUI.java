package cong.GUI;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JOptionPane;

import cong.CRS.CRS;
import cong.USERS.Admin;
import cong.COURSES.Course;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ReportMenuGUI {

    private JFrame frame;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    ReportMenuGUI window = new ReportMenuGUI();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public ReportMenuGUI() {
        initialize();
    }

    private void initialize() {

        frame = new JFrame();
        frame.setBounds(100, 100, 500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        Admin admin = new Admin("Admin", "Admin001", "System", "Admin");


        
        JButton btnAllCourses = new JButton("View All Courses");
        btnAllCourses.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                admin.viewAllCourses(CRS.courses);
            }
        });
        btnAllCourses.setBounds(150, 40, 200, 30);
        frame.getContentPane().add(btnAllCourses);


        
        
        
        JButton btnFullCourses = new JButton("View Full Courses");
        btnFullCourses.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                admin.viewFullCourses(CRS.courses);
            }
        });
        btnFullCourses.setBounds(150, 90, 200, 30);
        frame.getContentPane().add(btnFullCourses);


        
        JButton btnStudentsInCourse = new JButton("Students in a Course");
        btnStudentsInCourse.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String cid = JOptionPane.showInputDialog("Enter Course ID:");
                if (cid == null || cid.trim().isEmpty()) return;

                Course c = CRS.findCourseById(cid);

                if (c == null) {
                    JOptionPane.showMessageDialog(null, "Course not found.");
                } else {
                    admin.viewStudentNamesInCourse(c);
                }
            }
        });
        btnStudentsInCourse.setBounds(150, 140, 200, 30);
        frame.getContentPane().add(btnStudentsInCourse);


        
        JButton btnCoursesOfStudent = new JButton("Courses of a Student");
        btnCoursesOfStudent.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String fn = JOptionPane.showInputDialog("Student First Name:");
                if (fn == null || fn.trim().isEmpty()) return;

                String ln = JOptionPane.showInputDialog("Student Last Name:");
                if (ln == null || ln.trim().isEmpty()) return;

                admin.viewCoursesOfStudent(
                        CRS.students,
                        CRS.courses,
                        fn,
                        ln
                );
            }
        });
        btnCoursesOfStudent.setBounds(150, 190, 200, 30);
        frame.getContentPane().add(btnCoursesOfStudent);



        JButton btnSort = new JButton("Sort by Enrollment");
        btnSort.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                admin.sortCoursesByCurrent(CRS.courses);
                JOptionPane.showMessageDialog(null, "Courses sorted by enrollment.");
            }
        });
        btnSort.setBounds(150, 240, 200, 30);
        frame.getContentPane().add(btnSort);



        JButton btnBack = new JButton("Back");
        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                AdminMenuGUI window = new AdminMenuGUI();
                window.getFrame().setVisible(true);

                frame.dispose();
            }
        });
        btnBack.setBounds(150, 310, 200, 30);
        frame.getContentPane().add(btnBack);
    }

    public JFrame getFrame() {
        return frame;
    }
}
