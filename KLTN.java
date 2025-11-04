public class KLTN<T extends Student, V extends Supervisor> implements Comparable<KLTN<T, V>> {
    private T student;
    private V supervisor;
    private String thesisName;

    public KLTN(T student, V supervisor, String thesisName) {
        this.student = student;
        this.supervisor = supervisor;
        this.thesisName = thesisName;
    }

    public String getThesisName() {
        return thesisName;
    }

    public void setThesisName(String thesisName) {
        this.thesisName = thesisName;
    }

    @Override
    public int compareTo(KLTN<T, V> other) {
        return this.getThesisName().compareTo(other.getThesisName());
    }

    @Override
    public String toString() {
        return "- Khóa luận tốt nghiệp: " + thesisName.toUpperCase() + "\n" +
                " - Sinh viên: " + student.toString() + "\n" +
                " - Người hướng dẫn: " +  supervisor.toString();
    }
}
