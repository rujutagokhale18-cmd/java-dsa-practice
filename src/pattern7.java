import java.util.Scanner;

public class pattern7 {
    public static void print2(int n) {
        for (int i = 0 ; i < n; i++) {
            //spaces
            for (int j = 0; j < n-i-1; j++) {
                System.out.print(" ");
            }
            //stars
            for (int z=0;z < 2*i+1;z++){
                System.out.print("*");
            }

            //spaces
            for (int j = 0; j < n-i-1; j++) {
                System.out.print(" ");
            }


            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner num = new Scanner(System.in);
        int t = num.nextInt();
        for (int i = 0; i < t; i++) {
            int n = num.nextInt();
            print2(n);
        }

        num.close();
    }
}


