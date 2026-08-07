public class StudentMarks {

    private static final int PASS_MARK = 35;

    public static void main(String[] args) {

        int maths = 80;
        int science = 75;
        int english = 90;

        int total = maths + science + english;
        double average = total / 3.0;

        if (average >= PASS_MARK) {
            System.out.println("Student Result : PASS"); // Debug print
        } else {
            System.out.println("Student Result : FAIL"); // Debug print
        }

        System.out.println("Total Marks : " + total);      // Debug print
        System.out.println("Average : " + average);        // Debug print

        checkSubject("Maths", maths);
        checkSubject("Science", science);
        checkSubject("English", english);
    }

    private static void checkSubject(String subject, int marks) {
        if (marks < PASS_MARK) {
            System.out.println(subject + " : Failed"); // Debug print
        }
    }
}
