class myprogram{
    public static void tom(int... x){
        
        System.out.println("call var args method");

    }
    public static void main(String [] args){
        tom();
        tom(3);
        tom(10,5);
        tom(4,6,8);
    }
}