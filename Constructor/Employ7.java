package Constructor;

public class Employ7 {
    String name;
    int id;
    Employ7(String name, int id){
        this.name=name;
        this.id=id;
    }
    public  void getDetails(){
        System.out.println("name is "+name);
        System.out.println("id is "+id);
    }
    public static void main(String[] args) {
        Employ7 e1 = new Employ7("Ram",100);
        Employ7 e2 = new Employ7("Mohan",101);
        Employ7 e3 = new Employ7("sohan",103);
        // System.out.println(e1.name +" " + e1.id);
        // System.out.println(e2.name +" " + e2.id);
        // System.out.println(e3.name +" " + e3.id);
        e1.getDetails();
        e2.getDetails();
        e3.getDetails();

    }
}

