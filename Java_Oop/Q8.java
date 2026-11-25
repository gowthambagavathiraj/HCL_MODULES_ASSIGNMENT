import java.util.Scanner;

// Abstract base class representing an online course
abstract class Course {
    protected double courseFee;

    public Course(double courseFee) {
        this.courseFee = courseFee;
    }

    public abstract double calculateDiscount();

    public abstract String getCourseType();

    // Concrete method reusing abstract calculateDiscount()
    public double calculateFinalFee() {
        return courseFee - calculateDiscount();
    }
}

// Programming course offers a 10% discount
class ProgrammingCourse extends Course {
    public ProgrammingCourse(double courseFee) {
        super(courseFee);
    }

    @Override
    public double calculateDiscount() {
        return courseFee * 0.10;
    }

    @Override
    public String getCourseType() {
        return "Programming";
    }
}

// Data Science course offers a 15% discount
class DataScienceCourse extends Course {
    public DataScienceCourse(double courseFee) {
        super(courseFee);
    }

    @Override
    public double calculateDiscount() {
        return courseFee * 0.15;
    }

    @Override
    public String getCourseType() {
        return "Data Science";
    }
}

// Cloud course offers a 5% discount
class CloudCourse extends Course {
    public CloudCourse(double courseFee) {
        super(courseFee);
    }

    @Override
    public double calculateDiscount() {
        return courseFee * 0.05;
    }

    @Override
    public String getCourseType() {
        return "Cloud";
    }
}

public class Q8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int courseType = scanner.nextInt();
        double courseFee = scanner.nextDouble();

        // Abstract class reference used for runtime polymorphism
        Course course;

        if (courseType == 1) {
            course = new ProgrammingCourse(courseFee);
        } else if (courseType == 2) {
            course = new DataScienceCourse(courseFee);
        } else if (courseType == 3) {
            course = new CloudCourse(courseFee);
        } else {
            System.out.println("Invalid course type.");
            scanner.close();
            return;
        }

        System.out.println("Course Type: " + course.getCourseType());
        System.out.printf("Discount: %.2f%n", course.calculateDiscount());
        System.out.printf("Final Fee: %.2f%n", course.calculateFinalFee());

        scanner.close();
    }
}
