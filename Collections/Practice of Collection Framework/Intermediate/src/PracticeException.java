import java.util.InputMismatchException;
import java.util.Scanner;

class InvalidAge extends Exception {
    public InvalidAge(String message) {
        super(message);
    }
}

class InvalidMarks extends Exception {
    public InvalidMarks(String message) {
        super(message);
    }
}

public class PracticeException {

    String name;
    int age;
    int marks;

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getMarks() {
        return marks;
    }

    void detail() {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Enter your name");
            this.setName(sc.nextLine());

            System.out.println("Enter your Age");
            this.setAge(sc.nextInt());

            System.out.println("Enter your Marks");
            this.setMarks(sc.nextInt());

        } catch (Exception e) {
            throw new InputMismatchException("Please enter valid inputs!");
        }
    }

    static void checkAge(int age) throws InvalidAge {
        if (age < 18 || age > 60) {
            throw new InvalidAge("Invalid age! Please enter age between 18 and 60.");
        }
    }

    static void checkMarks(int marks) throws InvalidMarks {
        if (marks < 0 || marks > 100) {
            throw new InvalidMarks("Invalid marks! Please enter marks between 0 and 100.");
        }
    }

    public static void main(String[] args) {
        PracticeException pe = new PracticeException();



        try{
            pe.detail();
        }catch (InputMismatchException e){
            System.out.println(e.getMessage());
        }
             try{
                 checkAge(pe.getAge());
             }catch (InvalidAge e){
                 System.out.println(e.getMessage());
             }

        try{
           checkMarks(pe.getMarks());
        }catch (InvalidMarks e){
            System.out.println(e.getMessage());
        }

             finally {
            System.out.println("work Complete");
        }



    }
}
