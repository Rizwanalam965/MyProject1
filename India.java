public class India {
    int noStste;
    long gdp;


India(){
    this(28,34335346);
    System.out.println("no arg constructor");
}

India( int noStste,long gdp){
    System.out.println("2 arg is taken");
}


    India(long gdp){
        this(); // first this call stmt call default constructor and default 
                // ??and in default  definr this keyword with 2 arg parameter it will check where is
                //2 arg wala  cons kaha hai waha jayega or pahle usko execute karega and return hoga
                // ??then default cons. execute hoga and than gdp initilized hoha or print karenge to print hoga.
        this.gdp=gdp;
        

    }

}
