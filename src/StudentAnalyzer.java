import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StudentAnalyzer {

    public void printStudents(List<Student> students) {
        students.forEach(System.out::println);
    }

    public List<Student> filterGoodStudents(List<Student> students) {
        return students.stream()
                .filter(student -> student.getGrade() >= 4)
                .collect(Collectors.toList());
    }

    public String getSortedNames(List<Student> students) {
        return students.stream()
                .map(Student::getName)
                .sorted()
                .collect(Collectors.joining(", "));
    }

    public double getAverageGrade(List<Student> students) {
        return students.stream()
                .mapToInt(Student::getGrade)
                .average()
                .orElse(0.0);
    }

    public boolean hasExcellentStudent(List<Student> students) {
        return students.stream()
                .anyMatch(student -> student.getGrade() == 5);
    }

    public long countLowGrades(List<Student> students) {
        return students.stream()
                .filter(student -> student.getGrade() < 3)
                .count();
    }

    public Map<String, List<Student>> groupStudents(List<Student> students) {
        return students.stream()
                .collect(Collectors.groupingBy(Student::getGroup));
    }

    public void removeLowGrades(List<Student> students) {
        students.removeIf(student -> student.getGrade() < 3);
    }
}