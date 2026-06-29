package inputnilaimahasiswa;

public class KRS {

    private Course course;
    private double score;
    private String grade;
    private Lecturer lecturer;
    private int semester;
    private String nim; // ← tambah field nim

    public KRS(Course course, double score) {
        this.course = course;
        this.score = score;
        this.grade = setGrade();
    }

    public void setLecture(Lecturer lecturer) {
        this.lecturer = lecturer;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getNim() {
        return nim;
    }

    public Course getCourse() {
        return course;
    }

    public double getScore() {
        return score;
    }

    public String getGrade() {
        return grade;
    }

    public String setGrade() {
        if (score >= 85)
            return "A";
        else if (score >= 75)
            return "B";
        else if (score >= 60)
            return "C";
        else
            return "D";
    }
}