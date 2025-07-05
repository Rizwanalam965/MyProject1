package Encapsulation;

// public class Student {
//     String name;
//     int rollno;

//     public void display(){
//         System.out.println(this.name);
//         System.out.println(this.rollno);
//     }

// }



public class Student {
    private String name;
    private int rollno;


    //!------------- getter---------------
    public int getRollRo(){
        return this.rollno;

    }


    // ! ------------     setter    ----------------
    public void setName(String name){
        this.name=name;
    }
    public void setRollNo(int rollno){
        if(rollno<=0){
            throw new IllegalArgumentException("Invalid Args");
        }
        this.rollno=rollno;
    }

    public void display(){
        System.out.println(this.name);
        System.out.println("Student Roll NO is = "+this.rollno);
    }


}
