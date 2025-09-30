import java.util.Scanner;

class CourseIDException extends Exception{
  public CourseIDException(String s){
    super("Enrollment failed due to Course ID out of bound [10000 - 99999]");
  }
}

class AgeException extends Exception{
  public AgeException(String s){
    super("Enrollment failed due to Age out of bound [17-30]");
  }
}

class CreditsException extends Exception{
  public CreditsException(String s){
    super("Enrollment failed due to Credits out of bound [0-30]");
  }
}

class Student{
  private String name;
  private int age;
  private Integer courseID;
  private int credits;

  Scanner sc = new Scanner(System.in);

  public void setDetails(){
    System.out.print("Enter Name : ");
    this.name = sc.nextLine();
    System.out.print("Enter Age : ");
    this.age = sc.nextInt();
    System.out.print("Enter CourseID : ");
    this.courseID = sc.nextInt();
    System.out.print("Enter Credits : ");
    this.credits = sc.nextInt();

    sc.close();
  }

  public void displayDetails(){
    System.out.println("Student Name : " + this.name);
    System.out.println("Age : " + this.age);
    System.out.println("Course ID : " + this.courseID);
    System.out.println("Credits: " + this.credits);
  }

  public void validateDetails(){
    try{
      if(this.age < 17 || this.age > 30){
        throw new AgeException("Age Criteria did not match.");
      } else if(this.courseID < 10000 || this.courseID > 99999){
        throw new CourseIDException("Course ID out of range [10000 - 99999].");
      } else if(this.credits < 0 || this.credits > 30){
        throw new CreditsException("Credits out of range [0 - 30]");
      } else {
        System.out.println("Enrollment Successful!");
        this.displayDetails();
      }
    } catch (AgeException | CourseIDException | CreditsException e){
      System.out.println("Sorry!!!");
      System.out.println(e.getMessage());
    }
  }
}

public class StudentEnrollment{
  public static void main(String[] args){
    Student st = new Student();
    st.setDetails();
    st.validateDetails();
  }
}