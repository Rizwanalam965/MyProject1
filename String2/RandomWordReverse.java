public class RandomWordReverse {
    public static void main(String[] args) {
        String s = "  Mohan is here  ";
        String target = "here";
        wordPrint(s,target);
    }

    public static void wordPrint(String s ,String target) {
        // String word = "";
        String [] s1=s.split("\s+");
        StringBuilder  sb = new StringBuilder();
        for(String word:s1){
            if(word.equals(target)){
                sb.append(new StringBuilder(word).reverse()).append(" ");
            }else{
                sb.append(word).append(" ");
            }
        }
        System.out.println("output is :"+"\n"+sb.toString().trim());
    }
}
