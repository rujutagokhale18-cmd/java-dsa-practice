import java.util.Scanner;

public class pattern2 {
    public static void print2(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print("* ");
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


