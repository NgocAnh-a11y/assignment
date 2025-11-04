public class Advisor implements Supervisor {
    private String fullName;
    private String email;

    public Advisor(String fullName, String email) {
        this.fullName = fullName;
        this.email = email;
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
        return null;
    }

    @Override
    public String toString() {
        return "Name of advisor: " + fullName + "( " + email + " )";
    }
}
