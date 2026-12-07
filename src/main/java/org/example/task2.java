package org.example;
import java.util.Scanner;

    public class task2 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int n = sc.nextInt();
            int target = sc.nextInt();

            boolean[] dp = new boolean[target + 1];
            dp[0] = true; // сумму 0 можно набрать, не выбирая отрезки

            for (int i = 0; i < n; i++) {
                int length = sc.nextInt();

                for (int sum = target; sum >= length; sum--) {
                    if (dp[sum - length]) {
                        dp[sum] = true;
                    }
                }
            }

            System.out.println(dp[target] ? "YES" : "NO");
        }
    }
