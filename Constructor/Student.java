package Constructor;

public class Student {
    private String name;
	private int id;

	public String getName(){
	      return name;	
	}

	public void setName(String name){
	this.name=name;
	}
	public int getId(){
	     return id;
	}

	public void setId( int id){
	this.id=id;

	}
    public static void main(String[] args) {
        Student s1 = new Student();
        System.out.println(s1.getName());
        System.out.println(s1.getName());
        s1.setName("Rizwan");
        s1.setId(123);
        System.out.println(s1.getName());
        System.out.println(s1.getId());


    }

}
