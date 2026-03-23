package cong.USERS;

import java.util.ArrayList;

import javax.swing.JOptionPane;

import cong.COURSES.Course;
import cong.CRS.CRS;
import cong.INTERFACES.StudentMethods;

public class Student extends User implements StudentMethods{

	private static final long serialVersionUID = 1L;

	public Student(String userName, String password, String firstName, String lastName) {
		super(userName, password, firstName, lastName);
	}
	ArrayList<String> myCourseIDs = new ArrayList<>();
	
	@Override 
	public void registerToCourse(ArrayList<Course> courses) {

	    String id = JOptionPane.showInputDialog("Enter course ID:");
	    if (id == null || id.trim().isEmpty()) return;

	    Course c = findByID(id, courses);

	    if (c == null) {
	        JOptionPane.showMessageDialog(null, "Course not found.");
	        return;
	    }

	    if (c.registerStudent(getUserName())) {
	        myCourseIDs.add(id);
	        JOptionPane.showMessageDialog(null, "Registered for:\n" + c.summary());
	    } else {
	        JOptionPane.showMessageDialog(null, "Registration unsuccessful.");
	    }
	}

	
	
	@Override 
	public void withdrawFromCourse(ArrayList<Course> courses) {

	    String id = JOptionPane.showInputDialog("Enter course ID:");
	    if (id == null || id.trim().isEmpty()) return;

	    if (!myCourseIDs.contains(id)) {
	        JOptionPane.showMessageDialog(null, "You are not registered in this course.");
	        return;
	    }

	    Course c = findByID(id, courses);

	    boolean r = c.withdrawStudent(getUserName());

	    if (r) {
	        myCourseIDs.remove(id);
	        JOptionPane.showMessageDialog(null, "Withdrawn from course: " + id);
	    } else {
	        JOptionPane.showMessageDialog(null, "Withdraw failed.");
	    }
	}
	
	@Override
	public void viewMyCourses(ArrayList<Course> courses) {

	    if (myCourseIDs.isEmpty()) {
	        JOptionPane.showMessageDialog(null, "You are not enrolled in any courses.");
	        return;
	    }

	    StringBuilder sb = new StringBuilder("My Courses:\n\n");

	    for (String id : myCourseIDs) {
	        Course c = findByID(id, courses);
	        if (c != null) sb.append(c.summary()).append("\n\n");
	    }

	    JOptionPane.showMessageDialog(null, sb.toString());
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

	    JOptionPane.showMessageDialog(null, sb.toString());
	}
	
	
	
	@Override 
	public void viewNotFullCourses(ArrayList<Course> courses) {

	    StringBuilder sb = new StringBuilder("NOT FULL COURSES:\n\n");
	    boolean found = false;

	    for (Course c : courses) {
	        if (!c.isFull()) {
	            sb.append(c.summary()).append("\n\n");
	            found = true;
	        }
	    }

	    if (!found) sb.append("No available courses.");

	    JOptionPane.showMessageDialog(null, sb.toString());
	}
	
	
	
	public ArrayList<String> getCourseIDs() {
	    return myCourseIDs;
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


}
