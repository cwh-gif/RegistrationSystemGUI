package cong.COURSES;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Course implements Serializable{

	private static final long serialVersionUID = 1L;

	private String courseName; 
	private String courseID; 
	private String courseInstructor;
	private String courseSection;
	private String courseLocation;
	private List<String> studentsEnrolled;
	private int maxStudents;
	private int currentStudents;

	public Course(String courseName, String courseID, int max, int current, 
			ArrayList<String> studentNames, String instructor, 
			String section, String location) {
		this.courseName = courseName;
		this.courseID = courseID;
		this.maxStudents = Math.max(0, max);
		this.currentStudents = Math.max(0, Math.min(current, this.maxStudents));
		if (studentNames != null) {
		    this.studentsEnrolled = new ArrayList<>(studentNames);
		} else {
		    this.studentsEnrolled = new ArrayList<>();
		}
		this.courseInstructor = instructor;
		this.courseSection = section;
		this.courseLocation = location;
	}

	public String summary() {
		String summary =  String.format("%s (ID=%s, Sec=%s) | Instructor=%s | %d/%d | Location=%s",
				courseName, courseID, courseSection, courseInstructor, currentStudents, 
				maxStudents, courseLocation);
		return summary;
	}


	public String getCourseName() {
		return courseName;
	}

	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}

	public String getCourseID() {
		return courseID;
	}

	public void setCourseID(String courseID) {
		this.courseID = courseID;
	}

	public String getCourseInstructor() {
		return courseInstructor;
	}

	public void setCourseInstructor(String courseInstructor) {
		this.courseInstructor = courseInstructor;
	}

	public String getCourseSection() {
		return courseSection;
	}

	public void setCourseSection(String courseSection) {
		this.courseSection = courseSection;
	}

	public String getCourseLocation() {
		return courseLocation;
	}

	public void setCourseLocation(String courseLocation) {
		this.courseLocation = courseLocation;
	}

	public int getMaxStudents() {
		return maxStudents;
	}

	public void setMaxStudents(int maxStudents) {
		this.maxStudents = Math.max(0, maxStudents);
	    if (currentStudents > this.maxStudents) {
	        currentStudents = this.maxStudents;
	    }
	}

	public int getCurrentStudents() {
		return currentStudents;
	}

	public void setCurrentStudents(int currentStudents) {
		this.currentStudents = currentStudents;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	} 

	public List<String> getStudentUsernames() {
		return Collections.unmodifiableList(studentsEnrolled);
	}



	public Boolean isFull() {
		return currentStudents == maxStudents;
	}


	public boolean registerStudent(String username) {
		if (isFull()){
			return false;
		}
		if (username == null) {
			return false;
		}
		username = username.trim();
		if(username.isEmpty()) {
			return false;
		}
		if (studentsEnrolled.contains(username)) {
			return false;
		}
		studentsEnrolled.add(username);
		currentStudents = studentsEnrolled.size();
		return true;	
	}


	public boolean withdrawStudent(String username) {
		boolean removed = studentsEnrolled.remove(username);
		if(removed) currentStudents = studentsEnrolled.size();
		return removed;
	}

	@Override
	public String toString() {
		return "Course [courseName=" + courseName + ", courseID=" + courseID + ", courseInstructor=" + courseInstructor
				+ ", courseSection=" + courseSection + ", courseLocation=" + courseLocation + ", maxStudents="
				+ maxStudents + ", currentStudents=" + currentStudents + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(courseID, courseSection);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Course other = (Course) obj;
		return Objects.equals(courseID, other.courseID) && 
				Objects.equals(courseSection, other.courseSection);
	}

}
