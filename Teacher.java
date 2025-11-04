public class Teacher implements Supervisor {
    private String fullName;
    private String email;
    private String teacherID;
    private String title;

    public Teacher(String fullName, String email, String teacherID) {
        this.fullName = fullName;
        this.email = email;
        this.teacherID = teacherID;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTeacherID() {
        return teacherID;
    }

    public void setTeacherID(String teacherID) {
        this.teacherID = teacherID;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public String getFullName() {
        return fullName;
    }

    @Override
    public String getEmail() {
        return email;
    }

    @Override
    public String getID() {
        return teacherID;
    }

    @Override
    public String toString() {
        return "GV: " + title + "FullName: " + fullName + "(ID: " + teacherID + "Email: " + email + ")";
    }
}
