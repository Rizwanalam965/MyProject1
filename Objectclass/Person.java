package Objectclass;

public class Person {
    String name;
    int age;

    Person(String name, int age){
        this.name =name;
        this.age=age;

    }

    @Override
    public boolean equals(Object o){
        Person p = (Person)o;
        return this.age==p.age && this.name==p.name;
    }

    public int hashCode(){
        return Integer.hashCode(age) + name.hashCode();
    }

    public static void main(String[] args) {
        Person p1 =new Person("raju",20);
        Person p2 = new Person("raju",10);
        System.out.println(p1.hashCode());
        System.out.println(p2.hashCode());

    }

}
