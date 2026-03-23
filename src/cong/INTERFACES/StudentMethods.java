package cong.INTERFACES;

import java.util.ArrayList;

import cong.COURSES.Course;

public interface StudentMethods {
	
	void viewAllCourses(ArrayList<Course> courses);

	void registerToCourse(ArrayList<Course> courses);

	void withdrawFromCourse(ArrayList<Course> courses);

	void viewMyCourses(ArrayList<Course> courses);

	void viewNotFullCourses(ArrayList<Course> courses);
}
