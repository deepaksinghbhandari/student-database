// File: src/main/java/project/StudentDatabase/entity/Student.java
package project.StudentDatabase.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "students")
public class Student {

    @Id
    private String id;

    @Indexed(unique = true)
    private String email;

    private String name;
    private String phone;
    private String status;
    private String password;
    private String studentClass;
    private int mathMarks;
    private int scienceMarks;
    private int englishMarks;
    private int computerMarks;
    private boolean feesPaid;

    // Constructors
    public Student() {}

    public Student(String name, String email, String phone, String password) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.password = password;
        this.status = "Active";
        this.studentClass = "10-A";
        this.mathMarks = 0;
        this.scienceMarks = 0;
        this.englishMarks = 0;
        this.computerMarks = 0;
        this.feesPaid = false;
    }

    // Getters and Setters (keep all your existing getters/setters)
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getStudentClass() { return studentClass; }
    public void setStudentClass(String studentClass) { this.studentClass = studentClass; }
    public int getMathMarks() { return mathMarks; }
    public void setMathMarks(int mathMarks) { this.mathMarks = mathMarks; }
    public int getScienceMarks() { return scienceMarks; }
    public void setScienceMarks(int scienceMarks) { this.scienceMarks = scienceMarks; }
    public int getEnglishMarks() { return englishMarks; }
    public void setEnglishMarks(int englishMarks) { this.englishMarks = englishMarks; }
    public int getComputerMarks() { return computerMarks; }
    public void setComputerMarks(int computerMarks) { this.computerMarks = computerMarks; }
    public boolean isFeesPaid() { return feesPaid; }
    public void setFeesPaid(boolean feesPaid) { this.feesPaid = feesPaid; }
}