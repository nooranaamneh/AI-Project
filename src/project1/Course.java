package project1;

public class Course {

	private String courseCode;
	private int hours;
	private int enrollment;

	public Course(String courseCode, int hours, int enrollment) {
		this.courseCode = courseCode;
		this.hours = hours;
		this.enrollment = enrollment;
	}

	public String getCourseCode() {
		return courseCode;
	}

	public int getHours() {
		return hours;
	}

	public int getEnrollment() {
		return enrollment;
	}
}