package org.example;

 import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class task3{
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int W = sc.nextInt();

        int[] weight = new int[n];
        int[] value = new int[n];

        for (int i = 0; i < n; i++) {
            weight[i] = sc.nextInt();
            value[i] = sc.nextInt();
        }

        int[][] dp = new int[n + 1][W + 1];

        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= W; w++) {
                // Не брать предмет i - 1
                dp[i][w] = dp[i - 1][w];

                // Взять предмет, если он помещается
                if (weight[i - 1] <= w) {
                    int withItem = dp[i - 1][w - weight[i - 1]]
                            + value[i - 1];

                    if (withItem > dp[i][w]) {
                        dp[i][w] = withItem;
                    }
                }
            }
        }

        // Восстанавливаем выбранные предметы
        ArrayList<Integer> chosen = new ArrayList<>();
        int w = W;

        for (int i = n; i >= 1; i--) {
            if (dp[i][w] != dp[i - 1][w]) {
                chosen.add(i - 1); // индексация с нуля
                w -= weight[i - 1];
            }
        }

        Collections.reverse(chosen);

        System.out.println(dp[n][W]);
        for (int index : chosen) {
            System.out.print(index + " ");
        }
    }
}
