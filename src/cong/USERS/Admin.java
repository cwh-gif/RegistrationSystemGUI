package cong.USERS;

import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;

import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import cong.COURSES.Course;
import cong.CRS.CRS;
import cong.INTERFACES.AdminMethods;

public class Admin extends User implements AdminMethods{
	private static final long serialVersionUID = 1L;

	public Admin(String userName, String password, String firstName, String lastName) {
		super("Admin", "Admin001", firstName, lastName);
	}
 
	
	@Override
	public void createCourse(ArrayList<Course> courses) {

	    String name = JOptionPane.showInputDialog("Course Name:");
	    String id = JOptionPane.showInputDialog("Course ID:");
	    int max = Integer.parseInt(
	            JOptionPane.showInputDialog("Max Students:")
	    );
	    String instructor = JOptionPane.showInputDialog("Instructor:");
	    String section = JOptionPane.showInputDialog("Section:");
	    String location = JOptionPane.showInputDialog("Location:");

	    Course c = new Course(name, id, max, 0, new ArrayList<>(),
	            instructor, section, location);

	    courses.add(c);

	    JOptionPane.showMessageDialog(null, "Course Created!");
	}



	@Override
	public void deleteCourse(ArrayList<Course> courses) {

	    String id = JOptionPane.showInputDialog("Enter Course ID to Delete:");
	    Course c = findByID(id, courses);

	    if (c == null) {
	        JOptionPane.showMessageDialog(null, "Course not found.");
	        return;
	    }

	    courses.remove(c);
	    JOptionPane.showMessageDialog(null, "Course Deleted.");
	}

	
	
	
	@Override
	public void editCourse(ArrayList<Course> courses) {

	    String id = JOptionPane.showInputDialog("Enter Course ID:");
	    Course c = findByID(id, courses);

	    if (c == null) {
	        JOptionPane.showMessageDialog(null, "Course not found.");
	        return;
	    }

	    String menu =
	            "1) Max Students\n" +
	            "2) Instructor\n" +
	            "3) Section\n" +
	            "4) Location\n" +
	            "5) Cancel";

	    int choice = Integer.parseInt(
	            JOptionPane.showInputDialog(menu)
	    );

	    switch (choice) {
	        case 1:
	            int newMax = Integer.parseInt(
	                    JOptionPane.showInputDialog("New Max Students:")
	            );
	            c.setMaxStudents(newMax);
	            break;

	        case 2:
	            c.setCourseInstructor(
	                    JOptionPane.showInputDialog("New Instructor:")
	            );
	            break;

	        case 3:
	            c.setCourseSection(
	                    JOptionPane.showInputDialog("New Section:")
	            );
	            break;

	        case 4:
	            c.setCourseLocation(
	                    JOptionPane.showInputDialog("New Location:")
	            );
	            break;

	        case 5:
	            return;

	        default:
	            JOptionPane.showMessageDialog(null, "Invalid choice.");
	            return;
	    }

	    JOptionPane.showMessageDialog(null, "Course Updated.");
	}

	
	
	
	@Override
	public void displayCourse(ArrayList<Course> courses) {

	    String id = JOptionPane.showInputDialog("Enter Course ID:");
	    Course c = findByID(id, courses);

	    if (c == null) {
	        JOptionPane.showMessageDialog(null, "Course not found.");
	        return;
	    }

	    String result = c.summary() + "\n\nStudents:\n";

	    if (c.getStudentUsernames().isEmpty()) {
	        result += "(none)";
	    } else {
	        for (String name : c.getStudentUsernames()) {
	            result += name + "\n";
	        }
	    }

	    JOptionPane.showMessageDialog(null, result);
	}

	
	
	@Override
	public void viewAllCourses(ArrayList<Course> courses) {

	    if (courses.isEmpty()) {
	        JOptionPane.showMessageDialog(null, "No courses available.");
	        return;
	    }

	    StringBuilder sb = new StringBuilder("ALL COURSES:\n\n");

	    for (Course c : courses) {
	        sb.append(c.summary()).append("\n\n");
	    }

	    JTextArea textArea = new JTextArea(sb.toString());
	    textArea.setEditable(false);
	    textArea.setLineWrap(true);
	    textArea.setWrapStyleWord(true);

	    JScrollPane scrollPane = new JScrollPane(textArea);
	    scrollPane.setPreferredSize(new java.awt.Dimension(400, 300));

	    JOptionPane.showMessageDialog(null, scrollPane, 
	            "All Courses", JOptionPane.INFORMATION_MESSAGE);
	}




	@Override
	public void viewFullCourses(ArrayList<Course> courses) {

	    String result = "FULL COURSES:\n\n";
	    boolean found = false;

	    for (Course c : courses) {
	        if (c.isFull()) {
	            result += c.summary() + "\n\n";
	            found = true;
	        }
	    }

	    if (!found) {
	        result = "No full courses found.";
	    }

	    JOptionPane.showMessageDialog(null, result);
	}

	
	
	
	
	
	
	
	
	@Override
	public void writeFullCourses(ArrayList<Course> courses, String outFile) {
		
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(outFile))) {
			for(Course c: courses) {
				if(c.isFull()) {
					bw.write(c.summary());
					bw.newLine();
				}
			}
			System.out.println("Full courses written to " + outFile);
		} catch (IOException e) {
			System.out.println("Writing failed");
			e.printStackTrace();
		}
	}
	
	


	
	
	
	
	
	@Override
	public void viewStudentNamesInCourse(Course c) {

	    String result = "Students in " + c.getCourseID() + ":\n\n";

	    if (c.getStudentUsernames().isEmpty()) {
	        result += "(none)";
	    } else {
	        for (String s : c.getStudentUsernames()) {
	            result += s + "\n";
	        }
	    }

	    JOptionPane.showMessageDialog(null, result);
	}


	@Override
	public void viewCoursesOfStudent(ArrayList<Student> students,
	        ArrayList<Course> courses, String firstName, String lastName) {

	    Student target = null;

	    for (Student s : students) {
	        if (s.getFirstName().equalsIgnoreCase(firstName) &&
	            s.getLastName().equalsIgnoreCase(lastName)) {
	            target = s;
	            break;
	        }
	    }

	    if (target == null) {
	        JOptionPane.showMessageDialog(null, "Student not found.");
	        return;
	    }

	    String username = target.getUserName();
	    String result = "Courses for " + firstName + " " + lastName + ":\n\n";
	    boolean found = false;

	    for (Course c : courses) {
	        if (c.getStudentUsernames().contains(username)) {
	            result += c.summary() + "\n\n";
	            found = true;
	        }
	    }

	    if (!found) {
	        result += "No courses found.";
	    }

	    JOptionPane.showMessageDialog(null, result);
	}


	@Override
	public void sortCoursesByCurrent(ArrayList<Course> courses) {
	    courses.sort(Comparator.comparingInt(Course::getCurrentStudents));
	    JOptionPane.showMessageDialog(null, "Courses sorted by enrollment.");
	}

	
	

	//helper 
	private Course findByID(String id, ArrayList<Course> courses) {
		 if (id == null) return null;
		    String q = id.trim();
		    for (Course c : courses) {
		        String cid = c.getCourseID();
		        if (cid != null && cid.trim().equalsIgnoreCase(q)) return c;
		    }
		    return null;
	}
	
	private Course findByID(String id, String section,  ArrayList<Course> courses) {
		 if (id == null) return null;
		    String q = id.trim();
		    for (Course c : courses) {
		        String cid = c.getCourseID();
		        if (cid != null && cid.trim().equalsIgnoreCase(q)) return c;
		    }
		    return null;
	}




}
