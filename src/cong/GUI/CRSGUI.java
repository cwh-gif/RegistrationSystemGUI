package cong.GUI;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JLabel;

import cong.CRS.CRS;

import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class CRSGUI {

    private JFrame frame;



    
    public static void main(String[] args) {



        CRS.initData(); 

        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    CRSGUI window = new CRSGUI();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }


    public CRSGUI() {
        initialize();
    }

  
    
    
    
    private void initialize() {

        frame = new JFrame();
        frame.setBounds(100, 100, 500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        JLabel lblWelcome = new JLabel("Welcome to the Course Registration System");
        lblWelcome.setBounds(70, 25, 360, 30);
        frame.getContentPane().add(lblWelcome);

        JButton btnAdmin = new JButton("Admin Login");
        btnAdmin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                AdminLoginGUI window = new AdminLoginGUI();
                window.getFrame().setVisible(true);
                frame.dispose();
            }
        });
        btnAdmin.setBounds(170, 90, 150, 30);
        frame.getContentPane().add(btnAdmin);

        JButton btnStudent = new JButton("Student Login");
        btnStudent.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                StudentLoginGUI window = new StudentLoginGUI();
                window.getFrame().setVisible(true);
                frame.dispose();
            }
        });
        btnStudent.setBounds(170, 140, 150, 30);
        frame.getContentPane().add(btnStudent);

        JButton btnExit = new JButton("Exit");
        btnExit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
            }
        });
        btnExit.setBounds(170, 190, 150, 30);
        frame.getContentPane().add(btnExit);
    }



    public JFrame getFrame() {
        return frame;
    }
}
