import java.util.Scanner;

public class pattern4 {
    public static void print2(int n) {
        for (int i = 1; i <n+1; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i + " ");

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


