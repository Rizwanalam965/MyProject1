package Variables;

public class Program5 {
    int a = 10; // Non static variable or instance variable
    static int b = 20; // static variable 

    public static void main(String[] args) {
        int c = 30; // Local variable
        {
            int d = 40; // Local variable
        }
        int e = 60; // Local variable
    }

    int f = 70; // Non static variable or instance variable
    {
        int e = 80; // Non static variable or instance variable
    }
    static int h = 100; //  static variable

    int k = 120; // Non static variable or instance variable
}
