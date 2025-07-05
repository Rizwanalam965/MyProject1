package Object;

public class bean {
    String name;
    int age;
    String loc;


    //! By using methods 
    public void show(String name, int age, String loc){
        
        
        System.out.println(name);
        System.out.println(age);
        System.out.println(loc);

        
    }


    
    public static void main(String[] args) {
        bean b = new bean();

        //! By using variable Initilizer
        // b.name="Tanveer";
        // b.age=25;
        // b.loc="sector 27";
        // System.out.println("name is"+b.name);
        // System.out.println("age is "+b.age);
        // System.out.println("loc is "+b.loc);
        b.show("Ankir", 230, "sector27");


        
    }
}
