public class StudentMarks {

    private static final int PASS_MARK = 35;

    public static void main(String[] args) {

        int maths = 45;
        int science = 55;
        int english = 60;

        int total = maths + science + english;
        double average = total / 3.0;

        if (average >= PASS_MARK) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }

        System.out.println("Average = " + average);

        checkSubject("Maths", maths);
        checkSubject("Science", science);
        checkSubject("English", english);
    }

    public static void checkSubject(String subject, int mark) {
        if (mark < PASS_MARK) {
            System.out.println(subject + " Failed");
        }
    }
}
