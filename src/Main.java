import java.util.*;
public class Main{
 public static void main(String[] args){
  Scanner sc=new Scanner(System.in);
  ArrayList<Student> students=new ArrayList<>();
  while(true){
   System.out.println("1.Add 2.Report 3.Exit");
   int ch=sc.nextInt(); sc.nextLine();
   if(ch==1){
    System.out.print("ID: "); int id=sc.nextInt(); sc.nextLine();
    System.out.print("Name: "); String name=sc.nextLine();
    students.add(new Student(id,name));
   }else if(ch==2){
    for(Student s:students) System.out.println(s.id+" "+s.name);
   }else break;
  }
 }
}