import java.util.Scanner;
public class pattern1 {
    public static void print1(int n)
    {
        for(int i = 0; i< n ;i++){
            for(int j = 0; j< n; j++){
                System.out.print("*");
            }
         System.out.println();
        }
    }
    public static void main(String[] args){
        Scanner num= new Scanner(System.in);
        int t = num.nextInt();
        for(int i =0;i<t;i++){
            int n = num.nextInt();
            print1(n);
        }

        num.close();
    }
}

