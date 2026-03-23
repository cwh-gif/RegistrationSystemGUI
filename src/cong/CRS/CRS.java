package cong.CRS;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

import javax.swing.JOptionPane;

import cong.COURSES.Course;
import cong.INTERFACES.StudentMethods;
import cong.USERS.Admin;
import cong.USERS.Student;

public class CRS{

	public static ArrayList<Course> courses = new ArrayList<>();
	public static ArrayList<Student> students = new ArrayList<>();

	public static final String adminUsername = "Admin";
	public static final String adminPassword = "Admin001";
	
	static final String COURSES_SER = "courses.ser";
    static final String STUDENTS_SER = "students.ser";
    static final String FULL_COURSES_REPORT = "FullCourses.txt";
    static final String CSV_FILE = "MyUniversityCourses.csv";
    
    static final Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
    	
    	initData(); 
    	
    	while (true) {
    		System.out.println("\n=== Course Registration System (CRS) ===");
            System.out.println("1) Login as Admin");
            System.out.println("2) Login as Student");
            System.out.println("3) Create a new Student account");
            System.out.println("4) Exit (save & quit)");
            System.out.println();
            int choice = readInt("What would you like to do? ");
            
            switch (choice) {
                case 1-> adminLoginMenu();
                case 2-> studentLoginMenu();
                case 3-> createStudentAccount();
                case 4-> {
                    saveAll();
                    System.out.println("Goodbye!");
                    return;
                }
                default-> System.out.println("Invalid choice.");
            }
    	}
    }

    public static void initData() {
		boolean loadedSer = loadAll();
		if(!loadedSer) {
			readFromCSV(CSV_FILE, courses);
		}
	}


	private static boolean loadAll() {
		boolean okCourse = false;
		boolean okStudent = false; 
		//load courses
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(COURSES_SER))){
				Object o = ois.readObject();
				@SuppressWarnings("unchecked")
				ArrayList<Course> loaded = (ArrayList<Course>) o;
				if(loaded!=null) {
					courses = loaded;
				}
				else {
					courses = new ArrayList<>();
				}
				okCourse = true;
		} catch (FileNotFoundException e) {
		} catch (IOException e) {
			System.out.println("Couldn’t load courses: " + e.getMessage());
		} catch (ClassNotFoundException e) {
			System.out.println("Couldn’t load courses: " + e.getMessage());
		}
		
		//load students
		try (ObjectInputStream ois = new ObjectInputStream(
				new FileInputStream(STUDENTS_SER))){
			Object o = ois.readObject();
			@SuppressWarnings("unchecked")
			ArrayList<Student> loaded = (ArrayList<Student>) o;
			
			if(loaded!=null) {
				students = loaded;
			}
			else {
				students = new ArrayList<>();
			}
			okStudent = true;
		} catch (FileNotFoundException e) {
		} catch (IOException e) {
			System.out.println("Couldn’t load students: " + e.getMessage());
		} catch (ClassNotFoundException e) {
			System.out.println("Couldn’t load students: " + e.getMessage());
		}
		
		return okStudent && okCourse;
	}
	
	
	//serialize 
	public static void saveAll() {
		try(ObjectOutputStream oos = new ObjectOutputStream(
				new FileOutputStream(COURSES_SER))){
			oos.writeObject(courses);
		} catch (FileNotFoundException e) {
			System.out.println("Failed to save courses: " + e.getMessage());
			e.printStackTrace();
		} catch (IOException e) {
			System.out.println("Failed to save courses: " + e.getMessage());
			e.printStackTrace();
		}
		
		 try (ObjectOutputStream oos = new ObjectOutputStream(
				 new FileOutputStream(STUDENTS_SER))) {
	            oos.writeObject(students);
		 } catch (FileNotFoundException e) {
			System.out.println("Failed to save students: " + e.getMessage());
			e.printStackTrace();
		} catch (IOException e) {
			System.out.println("Failed to save students: " + e.getMessage());
			e.printStackTrace();
		}
	}
	
	
	
	//read courses from csv
	static void readFromCSV(String filename, ArrayList<Course> target) {
		File f = new File(filename);
		if (!f.exists()) {
            System.out.println("CSV not found: " + filename + " "
            		+ "(continuing with empty course list)");
            return;
        }
		
		try(BufferedReader br = new BufferedReader(new FileReader(f))){
			String line; 
			br.readLine();
			while((line=br.readLine())!=null) {
				String[] t = line.split(",");
				if(t.length<8) continue;
				
				String name = t[0].trim();
                String id = t[1].trim();
                int max = Integer.parseInt(t[2].trim());
                int current = Integer.parseInt(t[3].trim());
                String studentsJoined = t[4].trim();
                String instructor = t[5].trim();
                String section = t[6].trim();
                String location = t[7].trim();
                  
                ArrayList<String> regNames = new ArrayList<>();
                
                if (!studentsJoined.isEmpty()) {
                    for (String s : studentsJoined.split(";", -1)) { // or "\\|" if you use pipe
                        if (s == null) continue;
                        String v = s.trim();
                        if (v.isEmpty()) continue;
                        if ("NULL".equalsIgnoreCase(v)) continue;
                        regNames.add(v);
                    }
                }
                
                Course c = new Course(name, id, max, current, regNames, 
                		instructor, section, location);
                target.add(c); 
			}
			System.out.println("Loaded " + target.size() + " courses from CSV.");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	

	//admin login and actions
	public static void adminLoginMenu() {
		System.out.println("ADMIN LOGIN");
		System.out.println("Username: ");
		String u = sc.nextLine().trim();
		System.out.println("Password: ");
		String p = sc.nextLine().trim();
		if(adminUsername.equals(u) && adminPassword.equals(p)) {
			Admin admin = new Admin(u, p, "System", "Admin");
			adminMenu(admin);
		}
		else {
			System.out.println("Invalid username or passowrd");
		}
	}
	

	private static void adminMenu(Admin admin) {
		while (true) {
			System.out.println("\n-----Admin Menu-----");
            System.out.println("Courses Management:");
            System.out.println("1) Create a new course");
            System.out.println("2) Delete a course");
            System.out.println("3) Edit a course (all except ID and Name)");
            System.out.println("4) Display information for a given course (by course ID)");
            System.out.println("5) Register a student (create student account)");
            System.out.println("6) Reports");
            System.out.println("7) Exit to main");
            
            System.out.println();
            int choice = readInt("What would you like to do? ");
            
            switch (choice) {
            case 1 -> admin.createCourse(courses);
            case 2 -> admin.deleteCourse(courses);
            case 3 -> admin.editCourse(courses);
            case 4 -> admin.displayCourse(courses);
            case 5 -> createStudentAccount();
            case 6 -> adminReports(admin);
            case 7 -> { return; }
            default -> System.out.println("Invalid choice.");
            } 
		}
	}


	static void adminReports(Admin admin) {
		while (true) {
            System.out.println("\n=== Admin Reports ===");
            System.out.println("1) View all courses");
            System.out.println("2) View all courses that are FULL");
            System.out.println("3) Write to a file the list of courses that are FULL");
            System.out.println("4) View the names of students registered in a specific course");
            System.out.println("5) View the list of courses that a given student is registered in");
            System.out.println("6) Sort courses by the CURRENT number of registered students");
            System.out.println("7) Back");
            
            int choice = readInt("What would you like to do? ");

            switch (choice) {
                case 1-> admin.viewAllCourses(courses);
                case 2-> admin.viewFullCourses(courses);
                case 3-> admin.writeFullCourses(courses, FULL_COURSES_REPORT);
                case 4-> {
                	System.out.println("Course ID: ");
                    String cid = sc.nextLine();
                    Course c = findCourseById(cid);
                    if (c == null) System.out.println("Course not found.");
                    else admin.viewStudentNamesInCourse(c);
                }
                case 5-> {
                	System.out.println("Student first name: ");
                    String fn = sc.nextLine();
                    System.out.println("Student last name: ");
                    String ln = sc.nextLine();
                    admin.viewCoursesOfStudent(students, courses, fn, ln);
                }
                case 6-> {
                    admin.sortCoursesByCurrent(courses);
                    System.out.println("Courses sorted by current number of students.");
                }
                case 7-> { return; }
                default-> System.out.println("Invalid choice.");
            }
		}
	}
	
	
	
	//student login and actions 
	
	public static void studentLoginMenu() {
		System.out.println("-----STUDENT LOGIN-----");
		System.out.println("Username: ");
		String u = sc.nextLine().trim();
		System.out.println("Password: ");
		String p = sc.nextLine().trim();
		Student found = findStudent(u);
		if(found != null && found.getPassword().equals(p)) {
			studentMenu(found);
		}
		else {
			System.out.println("Invalid username or passowrd");
		}
	}
	
	private static void studentMenu(Student s) {
		while (true) {
            System.out.println("\n=== Student Menu (" + s.getFirstName() + " " + 
            s.getLastName() + ") ===");
            System.out.println("1) View all courses");
            System.out.println("2) View all courses that are NOT FULL");
            System.out.println("3) Register on a course");
            System.out.println("4) Withdraw from a course");
            System.out.println("5) View all courses I am registered in");
            System.out.println("6) Exit to main");
            
            int choice = readInt("What would you like to do? ");
            
            switch (choice) {
            case 1-> s.viewAllCourses(courses);
            case 2-> s.viewNotFullCourses(courses);
            case 3-> s.registerToCourse(courses);
            case 4-> s.withdrawFromCourse(courses);
            case 5-> s.viewMyCourses(courses);
            case 6-> { return; }
            default-> System.out.println("Invalid choice.");
            } 
		}
	}

	public static Student findStudent(String u) {
		for(Student s : students) {
			if(s.getUserName().equals(u)) {
				return s;
			}
		}
		return null;
	}

	
	
	
	public static void createStudentAccount() {

	    String u = JOptionPane.showInputDialog("Enter Username:");
	    if (u == null || u.trim().isEmpty()) {
	        JOptionPane.showMessageDialog(null, "Username cannot be empty.");
	        return;
	    }

	    String p = JOptionPane.showInputDialog("Enter Password:");
	    if (p == null || p.trim().isEmpty()) {
	        JOptionPane.showMessageDialog(null, "Password cannot be empty.");
	        return;
	    }

	    String f = JOptionPane.showInputDialog("Enter First Name:");
	    if (f == null || f.trim().isEmpty()) {
	        JOptionPane.showMessageDialog(null, "First name cannot be empty.");
	        return;
	    }

	    String l = JOptionPane.showInputDialog("Enter Last Name:");
	    if (l == null || l.trim().isEmpty()) {
	        JOptionPane.showMessageDialog(null, "Last name cannot be empty.");
	        return;
	    }

	    Student s = new Student(u, p, f, l);
	    students.add(s);

	    JOptionPane.showMessageDialog(null, "Student account created!");
	}

	
	
	
	
	public static Course findCourseById(String id) {
		 if (id == null) return null;
		    String q = id.trim();
		    for (Course c : courses) {
		        String cid = c.getCourseID();
		        if (cid != null && cid.trim().equalsIgnoreCase(q)) return c;
		    }
		    return null;
	}
	
	
	static Course findCourseById(String id, String section) {
	    if (id == null) return null;
	    String qId  = id.trim();
	    String qSec = (section == null) ? "" : section.trim();

	    if (qSec.isEmpty()) {
	        return findCourseById(qId);
	    }

	    for (Course c : courses) {                  
	        String cid = c.getCourseID();
	        String sec = c.getCourseSection();
	        boolean idMatch  = (cid != null) && cid.trim().equalsIgnoreCase(qId);
	        boolean secMatch = (sec != null) && sec.trim().equalsIgnoreCase(qSec);
	        if (idMatch && secMatch) {
	            return c;
	        }
	    }
	    return null;                                
	}
	
	
	
	public static String readString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine();
    }
	
	public static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }

}

	
