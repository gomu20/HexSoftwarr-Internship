import java.util.HashMap;
import java.util.Scanner;
public class StudentMain {

    String studentname;
    int studentid;
    HashMap<String, Integer> grades;

   public StudentMain(String studentname, int studentid, HashMap<String, Integer> grades) {
        this.studentname = studentname;
        this.studentid = studentid;
        this.grades = grades;
    }

    int total=0;
   public void calc() {
        System.out.println("\n--- Progress Report ---");
        System.out.println("Student Name: " + studentname);
        System.out.println("Student ID  : " + studentid);
        System.out.println("Grades:");
        grades.forEach((subject, mark) ->
                System.out.println(subject + " : " + mark)
        );
       
       for(int totmarks:grades.values()) {
    	   total+=totmarks;
       } 
       double avg=total/(double)grades.size();
      
       System.out.println("Total Marks : " + total);
       System.out.println("Average     : " + avg);
       System.out.println("Grade       : " + Grade(avg));
    } 
       public static String Grade(double avg) {
       if(avg>=90)  return "A";
       else if (avg>=60 ) return "B";
       else if (avg>=40 ) return "C";
       else return "fail";
       
       }
       
 public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Your Progress Report");
        
        System.out.print("Enter Student Name: ");
        String studentname = sc.nextLine();

        System.out.print("Enter Student ID: ");
        int studentid = sc.nextInt();

        HashMap<String, Integer> grades = new HashMap<>();

        System.out.print("Enter Tamil mark: ");
        grades.put("Tamil", sc.nextInt());

        System.out.print("Enter English mark: ");
        grades.put("English", sc.nextInt());

        System.out.print("Enter Maths mark: ");
        grades.put("Maths", sc.nextInt());

        System.out.print("Enter Science mark: ");
        grades.put("Science", sc.nextInt());
        

        System.out.print("Enter Social mark: ");
        grades.put("Social", sc.nextInt());
        StudentMain sm = new StudentMain(studentname, studentid, grades);

        
        sm.calc();
        
    }
}
