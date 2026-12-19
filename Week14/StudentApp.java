package Week14;

import java.util.ArrayList;

public class StudentApp {
    Student s1 = new Student(1,"Anu",80.5);
    Student s2 = new Student(2,"Ravi",70.5);
    Student s3 = new Student(1,"Raju",90.5);   
    ArrayList al = new ArrayList();
    al.add(s1);
    al.add(s2);
    al.add(s3);
    System.out.println(al);
    Collections.sort(al);
    System.out.println(al);
    
    
}
