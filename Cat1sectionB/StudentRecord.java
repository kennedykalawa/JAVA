//package Cat1sectionB;
public class StudentRecord {
    // Attributes/Fields
    private String studentID;
    private String name;
    private String course;

    // Constructor to initialize the fields
    public StudentRecord(String studentID, String name, String course) {
        this.studentID = studentID;
        this.name = name;
        this.course = course;
    }

    // Method to display student details
    public void displayInfo() {
        System.out.println("\n--- Student Details ---");
        System.out.println("Student ID : " + studentID);
        System.out.println("Name       : " + name);
        System.out.println("Course     : " + course);
    }
}

