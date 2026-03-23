package cong.INTERFACES;

import java.util.ArrayList;

import cong.COURSES.Course;
import cong.USERS.Student;

public interface AdminMethods {
	
	void createCourse(ArrayList<Course> courses);
    void deleteCourse(ArrayList<Course> courses);
    void editCourse(ArrayList<Course> courses);
    void displayCourse(ArrayList<Course> courses);
    
    void viewAllCourses(ArrayList<Course> courses);
    void viewFullCourses(ArrayList<Course> courses);
    void writeFullCourses(ArrayList<Course> courses, String outFile);
    void viewStudentNamesInCourse(Course c);
    void viewCoursesOfStudent(ArrayList<Student> students, ArrayList<Course> 
    courses, String firstName, String lastName);
    void sortCoursesByCurrent(ArrayList<Course> courses);
	
}
