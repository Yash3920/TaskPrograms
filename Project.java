package taskprogram;

import java.util.Scanner;

public class Project {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the tutorial location:");
        String loc = sc.nextLine();
        System.out.println("Enter the teacher name:");
        String teacher = sc.nextLine();
        
        Tutorial tuto = new Tutorial(loc, teacher);
         
        boolean control = true;
        while(control){

        
            System.out.println("Enter the choice 1-4:");
            int choice = sc.nextInt();
            
            switch (choice) {
                case 1:
                    tuto.addStudent(null);
                    break;
                case 2:
                    tuto.removeStudent();
                    break;
                case 3:
                    tuto.stu.studentdetails();
                    break;
                case 4:
                    {
                        System.out.println("exit");
                        control = false;
                    }
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
class Student {
    private String sname;
    private int sid;
    private float percentage;

    public String getSname() {
        return sname;
    }
    public String getSid() {
        return String.valueOf(sid);
    }
    public float getPercentage() {
        return percentage;
    }

    public Student(String sname, int sid, float percentage) {
        this.sname = sname;
        this.sid = sid;
        this.percentage = percentage;
    }
    
    public void studentdetails() {
        System.out.println("Student Name: " + getSname());
        System.out.println("Student ID: " + getSid());
        System.out.println("Percentage: " + getPercentage());
    }
}

class Tutorial
{ 
    String location;
    String teacher;
    Student stu;


     Tutorial(String location, String teacher) {
        this.location = location;
        this.teacher = teacher;
    
    }
public void addStudent(Student stu) {

    if (this.stu == null) {
        
      Scanner s = new Scanner(System.in);
      System.out.println("Enter Student Name:");
      String sname = s.nextLine();
      System.out.println("Enter Student ID:");
      int sid = s.nextInt();
      System.out.println("Enter Percentage:");
      float percentage = s.nextFloat();
      Student newStu = new Student(sname, sid, percentage);
      this.stu = newStu;
      System.out.println("Student added to the tutorial.");
    }
    else {
      System.out.println("Tutorial already has a student assigned.");
    }
}

public void removeStudent() {
    if (stu != null) {
        stu = null;
        System.out.println("Student removed from the tutorial.");
    } else {
        System.out.println("No student assigned to the tutorial.");
    }
    
}

public void tutorialdetails() {
    System.out.println("Tutorial Location: " + location);
    System.out.println("Tutorial Teacher: " + teacher);
}
}