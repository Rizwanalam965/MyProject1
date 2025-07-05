package Encapsulation;

// public class StuTest {
//     public static void main(String[] args) {
//         Student S=new Student();
//         S.rollno=-1; //? any one can access out of the class  and change the value rollno as a minus(-) but rollno  is not in minus alwayas
//         S.display();
//     }
// }



public class StuTest {
    public static void main(String[] args) {
        Student S=new Student();
       S.setRollNo (1);
       S.setName("Rizwan");
        S.display();
    }
}
