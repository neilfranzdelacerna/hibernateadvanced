package com.spring.hibernate_advanced_demo;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.spring.hibernate_advanced_demo.dao.AppDao;
import com.spring.hibernate_advanced_demo.entity.Course;
import com.spring.hibernate_advanced_demo.entity.Instructor;
import com.spring.hibernate_advanced_demo.entity.InstructorDetail;
import com.spring.hibernate_advanced_demo.entity.Review;
import com.spring.hibernate_advanced_demo.entity.Student;

@SpringBootApplication
public class HibernateAdvancedDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(HibernateAdvancedDemoApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(AppDao app) {
        return runner -> {
//            createInstructor(app);
//            findInstructor(app);
//            deleteInstructor(app);
//            findInstructorDetail(app);
//            deleteInstructorDetail(app);
//            createInstructorWithCourses(app);
//            findInstructorWithCourses(app);
//            findCoursesForInstructor(app);
//            findInstructorWithCoursesJoinFetch(app);
//            updateInstructor(app);
//            deleteInstructorOnly(app);
//            createCourseAndReviews(app);
//            retrieveCourseAndReviews(app);
//            deleteCourseAndReviews(app);
//            createCourseAndStudents(app);
//            findCourseAndStudents(app);
//            findStudentAndCourses(app);
//            addMoreCoursesForStudent(app);
//            deleteCourseById(app);
            deleteStudent(app);
        };
	}
	
	private void createInstructor(AppDao app) {
	    //create the instructor and details
	    Instructor ins = new Instructor("Lionel",
	                                    "Messi",
	                                    "lm.10@fifa.com");
	    InstructorDetail deets = new InstructorDetail("PE",
	                                                    "Football");
	    
	    Instructor ins1 = new Instructor("Victor",
                                        "Wembanyama",
                                        "younggoat@nba.com");
	    InstructorDetail deets1 = new InstructorDetail("Philosophy",
                                                        "Basketball");
	    
	    Instructor ins2 = new Instructor("Faker",
                                        "Korea",
                                        "unkillabledemonking@lol.com");
	    InstructorDetail deets2 = new InstructorDetail("ICT",
                                                        "League of Legends");
	    //associate the objects
	    ins.setInstructorDeets(deets);
	    ins1.setInstructorDeets(deets1);
	    ins2.setInstructorDeets(deets2);
	    
	    //save the instructor
	    //this will also save the details object
	    //because of the CascadeType.ALL
	    System.out.println("Information saved!");
	    app.save(ins);
	    app.save(ins1);
	    app.save(ins2);
	}
	
	private void findInstructor(AppDao app) {
	    int id = 1;
	    System.out.println("Find id: " + id);
	    
	    Instructor ins = app.findInstructorById(id);
	    
	    System.out.println("Instructor: " + ins);
	    System.out.println("Details: " + ins.getInstructorDeets());
	}
	
	private void deleteInstructor(AppDao app) {
	    int id = 1;
	    System.out.println("Delete ID: " + id);
	    
	    app.deleteInstructorId(id);
	    System.out.println("Deleted Successfully!");
	}
	
	private void findInstructorDetail(AppDao app) {
	    //get the instructor detail object
	    int id = 3;
	    InstructorDetail inDeets = app.findInstructorDetailById(id);
	    
	    //print the instructor detail
	    System.out.println("Details: " + inDeets);
	    
	    //print the associated instructor
	    System.out.println("Instructor: " + inDeets.getInstructor());
	}
	
	private void deleteInstructorDetail(AppDao app) {
	    int id = 3;
	    System.out.println();
	    
	    app.deleteInstructorDetail(id);
	    System.out.println("Deleted successfully!");
	}
	
	private void createInstructorWithCourses(AppDao app) {
	    //create the instructor and details
	    Instructor ins = new Instructor("Peri",
	                                    "Winkle",
	                                    "per.winkle@example.com");
	    InstructorDetail deets = new InstructorDetail("Science",
	                                                    "Sprinkling dust");
	    
	    //associate the objects
	    ins.setInstructorDeets(deets);
	    
	    //create courses
	    Course course1 = new Course("Physics");
	    Course course2 = new Course("Biology");
	    
	    //add courses to instructor
	    ins.add(course1);
	    ins.add(course2);
	    
	    //sace the instructor
	    System.out.println("Courses saved: " + ins.getCourses());
	    app.save(ins);
	}
	
	private void findInstructorWithCourses(AppDao app) {
	    int id = 4;
	    System.out.println("Find instructor id: " + id);
	    
	    Instructor ins = app.findInstructorById(id);
	    
	    System.out.println("Instructor: " + ins);
	    System.out.println("Courses: " + ins.getCourses());
	}
	
	private void findCoursesForInstructor(AppDao app) {
	    int id = 4;
	    
	    //find the instructor
	    System.out.println("Find instructor id: " + id);
	    Instructor ins = app.findInstructorById(id);
	    
	    System.out.println("Instructor: " + ins);
	    
	    //find courses for instructor
	    System.out.println("Courses from id; " + id);
	    List<Course> courses = app.findCoursesByInstructorId(id);
	    
	    //associate the objects
	    ins.setCourses(courses);
	    
	    //get the courses
	    System.out.println(ins.getCourses());
	}
	
	private void findInstructorWithCoursesJoinFetch(AppDao app) {
	    int id = 4;
	    System.out.println("Find instructor id: " + id);
	    
	    Instructor ins = app.findInstructorByIdJoinFetch(id);
	    
	    System.out.println("Instructor: " + ins);
	    System.out.println("Courses: " + ins.getCourses());
	    System.out.println("Details: " + ins.getInstructorDeets());
	}
	
	private void updateInstructor(AppDao app) {
	    int id = 2;
	    System.out.println("Find instructor id: " + id);
	    
	    Instructor ins = app.findInstructorById(id);
	    
	    //change instructor's data
	    ins.setLastName("Goat");
	    
	    //update the data
	    System.out.println("Updated!");
	    app.update(ins);
	}
	
	private void deleteInstructorOnly(AppDao app) {
	    int id = 3;
	    System.out.println("Delete instructor: " + id);
	    
	    app.deleteInstructorById(id);
	    System.out.println("Deleted successfully!");
	}
	
	private void createCourseAndReviews(AppDao app) {
	    //create a course
//	    Course course = new Course("How to train your dragon na may tatoong sisiw");
//	    //add some reviews
//	    course.addReview(new Review("Ang lakas, kahit magtulongtulong pa kayo"));
//	    course.addReview(new Review("Oniisan daisuki"));
//	    course.addReview(new Review("Nah I'd win"));
	    
	    Course course = new Course("Nihongo");
        //add some reviews
        course.addReview(new Review("ichirite"));
        course.addReview(new Review("mibininde"));
        course.addReview(new Review("giite giide shishite"));
	    
	    //save the course
	    System.out.println("Course saved!");
	    app.save(course);
	}
	
	private void retrieveCourseAndReviews(AppDao app) {
	    int id = 3;
	    System.out.println("Get course and reviews from id: " + id);
	    //get the course and reviews
	    Course course = app.findCourseAndReviewsByCourseId(id);
	    
	    //print the course
	    System.out.println(course);
	    
	    //print the reviews
	    System.out.println(course.getReview());
	}
	
	private void deleteCourseAndReviews(AppDao app) {
	    int id = 4;
	    System.out.println("Delete course: " + id);
	    
	    app.deleteCourseById(id);
	    System.out.println("Deleted successfully!");
	}
	
	private void createCourseAndStudents(AppDao app) {
	    //create a course
	    Course course = new Course("How to make sky blue");
	    
	    //create the students
	    Student student1 = new Student("Jesse", "Pinkman", "yo@breakingbad.com");
	    Student student2 = new Student("Saul", "Goodman", "bettercallme@breakingbad.com");
	    
	    //add student to the course
	    course.addStudent(student1);
	    course.addStudent(student2);
	    
	    //save the course and associated students
	    app.save(course);
	    System.out.println("Successfully enrolled!");
	}
	
	private void findCourseAndStudents(AppDao app) {
	    int id = 5;
	    Course course = app.findCourseAndStudentByCourseId(id);
	    
	    System.out.println("Course: " + course);
	    System.out.println("Students: " + course.getStudents());
	}
	
	private void findStudentAndCourses(AppDao app) {
	    int id = 1;
	    Student student = app.findStudentAndCoursesByStudentId(id);
	    
	    System.out.println("Student: " + student);
	    System.out.println("Courses: " + student.getCourses());
	}
	
	private void addMoreCoursesForStudent(AppDao app) {
	    int id = 1;
	    Student student = app.findStudentAndCoursesByStudentId(1);
	    
	    Course course1 = new Course("How to deal");
	    Course course2 = new Course("How to get goth baddies");
	    Course course3 = new Course("How to be do character development");
	    
	    student.addCourse(course1);
	    student.addCourse(course2);
	    student.addCourse(course3);
	    
	    System.out.println("Successfully enrolled to new courses!");
	    
	    app.update(student);
	}
	
	private void deleteCourseById(AppDao app) {
	    int id = 8;
	    System.out.println("Delete course: " + id);
	    
	    app.deleteCourseById(id);
	    System.out.println("Deleted successfully!");
	}
	
	private void deleteStudent(AppDao app) {
	    int id = 2;
	    System.out.println("Delete student: " + id);
	    
	    app.deleteStudentById(id);
	    System.out.println("Deleted successfully!");
	}
}
