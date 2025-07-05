package Interface;

public   class BookEditor implements Book {

        

    @Override
    public void read(){
        System.out.println("start read");
    }

    @Override
    public void editBook(){
        System.out.println("Editing");
    }


    @Override
    public void checkAutherDetails(){
        System.out.println("Auther details Displayed");
    }


    @Override
    public void summary(){
        System.out.println("book summery details");
    }


   



}
