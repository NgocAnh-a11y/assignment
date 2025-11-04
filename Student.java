public class Student {
    private String fullName;
    private String studentID;
    private String email;

    public Student (String fullName, String idStudent, String email) {
        this.fullName = fullName;
        this.studentID = studentID;
        this.email = email;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getStudentID() {
        return studentID;
    }

    public void setIdStudent(String idStudent) {
        this.studentID = studentID;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Sv: " + fullName + "(ID: " + studentID + "Email: " + email + ")";
    }
}