
import java.io.*;
import java.util.*;

public class Solution {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;

    static int T, N, K;
    static int[] dp;

    public static void main(String[] args) throws Exception {
        T = Integer.parseInt(br.readLine());

        for(int tc=1; tc<=T; tc++) {
            st = new StringTokenizer(br.readLine());
            N = Integer.parseInt(st.nextToken());
            K = Integer.parseInt(st.nextToken());

            dp = new int[K+1];

            for(int i=0; i<N; i++) {
                st = new StringTokenizer(br.readLine());
                int V = Integer.parseInt(st.nextToken());
                int C = Integer.parseInt(st.nextToken());

                for(int j=K; j>=V; j--) {
                    dp[j] = Math.max(dp[j], dp[j-V] + C);
                }
            }

            sb.append("#").append(tc).append(" ").append(dp[K]).append("\n");
        }

        System.out.print(sb);
    }
}
