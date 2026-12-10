
import java.util.ArrayList;

public class Student {
    private String studentId;
    private String name;
    private ArrayList<Double> marks;

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        this.marks = new ArrayList<>();
    }

    public void addMarks(double mark) {
        marks.add(mark);
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Double> getMarks() {
        return marks;
    }

    public double getTotal() {
        double total = 0;
        for (double mark : marks) {
            total += mark;
        }
        return total;
    }

    public double getAverage() {
        if (marks.isEmpty()) return 0;
        return getTotal() / marks.size();
    }

    public double getHighest() {
        if (marks.isEmpty()) return 0;
        double highest = marks.get(0);
        for (double mark : marks) {
            if (mark > highest) highest = mark;
        }
        return highest;
    }

    public double getLowest() {
        if (marks.isEmpty()) return 0;
        double lowest = marks.get(0);
        for (double mark : marks) {
            if (mark < lowest) lowest = mark;
        }
        return lowest;
    }

    public String getGrade() {
        double avg = getAverage();

        if (avg >= 90) return "A+";
        if (avg >= 80) return "A";
        if (avg >= 70) return "B";
        if (avg >= 60) return "C";
        if (avg >= 50) return "D";
        return "F";
    }
}
