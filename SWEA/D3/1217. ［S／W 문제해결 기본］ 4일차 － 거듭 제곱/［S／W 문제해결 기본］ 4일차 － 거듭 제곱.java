import java.util.Scanner;

public class Solution {
    // n^m = n * n^(m-1), m == 0 이면 1
    static int pow(int n, int m) {
        if (m == 0) return 1;
        return n * pow(n, m - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        for (int t = 0; t < 10; t++) {
            int tc = sc.nextInt();
            int n = sc.nextInt();
            int m = sc.nextInt();
            System.out.println("#" + tc + " " + pow(n, m));
        }
    }
}