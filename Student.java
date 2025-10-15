import java.util.*;

public class Student {
    private String name;
    private String rollNumber;
    private Map<String, Integer> marks = new HashMap<>();

    public Student(String name, String rollNumber) {
        this.name = name;
        this.rollNumber = rollNumber;
    }

    public String getName() { return name; }
    public String getRollNumber() { return rollNumber; }
    public Map<String, Integer> getMarks() { return marks; }

    public void addMark(String subject, int mark) {
        marks.put(subject, mark);
    }

    public double getAverage() {
        if (marks.isEmpty()) return 0;
        return marks.values().stream().mapToInt(Integer::intValue).average().orElse(0);
    }

    public String getGrade() {
        double avg = getAverage();
        if (avg >= 90) return "A";
        if (avg >= 75) return "B";
        if (avg >= 60) return "C";
        if (avg >= 50) return "D";
        return "F";
    }

    @Override
    public String toString() {
        return name + " | " + rollNumber + " | Avg: " + getAverage() + " | Grade: " + getGrade();
    }

    public String toCSV() {
        StringBuilder sb = new StringBuilder(name + "," + rollNumber);
        for (Map.Entry<String,Integer> e : marks.entrySet()) {
            sb.append("," + e.getKey() + ":" + e.getValue());
        }
        return sb.toString();
    }

    public static Student fromCSV(String line) {
        String[] parts = line.split(",", 3);
        if (parts.length < 2) return null;
        Student s = new Student(parts[0], parts[1]);
        if (parts.length == 3) {
            String[] subjects = parts[2].split(",");
            for (String sub : subjects) {
                String[] kv = sub.split(":");
                if (kv.length == 2) s.addMark(kv[0], Integer.parseInt(kv[1]));
            }
        }
        return s;
    }
}
