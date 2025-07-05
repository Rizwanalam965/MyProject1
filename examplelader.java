// public class examplelader {
//     //   here o/p will show only one  
//     //  but  condition 2 , 3 , 4 whatever  condition is true  o/p is only one will come
//     // these is the difference b/w  if else ladder and  simple if 
//     public static void main(String [] args){
//         int n=55;
//         if( n<60){
//             System.out.println(n);
//         }
//         else if(n>20){
//             System.out.println(n +"it is 2nd condition");
//         }

//         else if(n>20 && n<10){
//             System.out.println(n);
//         }
//         else if(n>20 || n<10){
//             System.out.println(n);
//         }
//         else {
//             System.out.println("rizwan");
//         }
//     }
// }




// Here same  program  i am checking  with the  help of  Simple if 
//  and output  will be  2  
//  whenever the condition is true  the corosponding output will show
//  2 condition true o/p is 2, 3 cond. true o/p 3

public class examplelader {
    public static void main(String [] args){
        int n=55;
        if( n<10){
            System.out.println(n);
        }
         if(n>20){
            System.out.println(n +"it is 2nd condition");
        }

         if(n>20 && n<10){
            System.out.println(n);
        }
         if(n>20 || n<10){
            System.out.println(n);
        }
        
    }
}
