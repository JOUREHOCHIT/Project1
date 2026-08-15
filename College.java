import java.util.ArrayList;
import java.util.Random;

public class College {
    private ArrayList<Student> students;
    private Library library;
    private Random random;

    public College(int numStudents, int numTextBooks) {
        students = new ArrayList<>();
        library = new Library(numTextBooks);
        random = new Random();

        for (int i = 1; i <= numStudents; i++) {
            students.add(new Student("Student" + i, library));
        }
    }

    public void describe() {
        System.out.println("The college currently has " + students.size() + " hard-working students");
        library.describe();
    }

    private void nextStep() {
        if (students.isEmpty()) {
            System.out.println("Everything has gone quiet.");
        } else {
            int randomIndex = random.nextInt(students.size());
            Student randomStudent = students.get(randomIndex);

            if (randomStudent.finishedStudies()) {
                students.remove(randomStudent);
                System.out.println("Student " + randomStudent.getName() + " has graduated and left the college.");
            } else {
                randomStudent.study();
            }
        }
    }

    public void runCollege(int nSteps) {
        for (int step = 1; step <= nSteps; step++) {
            System.out.println("Step " + step);
            describe();
            nextStep();
        }
    }

    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println("Usage: java College <numStudents> <numTextBooks> <numSteps>");
            System.exit(1);
        }

        int numStudents = Integer.parseInt(args[0]);
        int numTextBooks = Integer.parseInt(args[1]);
        int numSteps = Integer.parseInt(args[2]);

        College college = new College(numStudents, numTextBooks);
        college.runCollege(numSteps);
    }
}

