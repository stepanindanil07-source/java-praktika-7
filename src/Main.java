import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        StudentAnalyzer analyzer = new StudentAnalyzer();

        List<Student> students = new ArrayList<>();

        students.add(new Student("Алексей", "У-243", 5));
        students.add(new Student("Мария", "У-243", 4));
        students.add(new Student("Иван", "У-243", 3));
        students.add(new Student("Ольга", "У-254", 5));
        students.add(new Student("Дмитрий", "У-243", 2));
        students.add(new Student("Анна", "У-253", 4));
        students.add(new Student("Сергей", "У-254", 3));
        students.add(new Student("Екатерина", "У-253", 1));


        System.out.println("Все студенты:");
        analyzer.printStudents(students);

        System.out.println("Фильтрация студентов с оценкой не ниже 4:");
        List<Student> goodStudents = analyzer.filterGoodStudents(students);

        System.out.println("\nСтуденты с оценкой не ниже 4:");
        analyzer.printStudents(goodStudents);

        System.out.println("\nИмена по алфавиту:");
        System.out.println(analyzer.getSortedNames(students));

        System.out.println("\nСредняя оценка:");
        System.out.println(analyzer.getAverageGrade(students));


        System.out.println("\nЕсть ли отличник:");
        System.out.println(analyzer.hasExcellentStudent(students));

        System.out.println("Количество оценок ниже 3:");
        System.out.println(analyzer.countLowGrades(students));


        Map<String, List<Student>> groupedStudents =
                analyzer.groupStudents(students);

        System.out.println("\nГруппировка по группам:");

        groupedStudents.forEach((group, groupStudents) -> {
            System.out.println(group + ": " + groupStudents);
        });


        analyzer.removeLowGrades(students);

        System.out.println("\nСписок после удаления студентов с оценкой ниже 3:");
        analyzer.printStudents(students);
    }
}