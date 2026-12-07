package org.example;

import java.util.Scanner;

public class task1 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int rows = sc.nextInt();
            int cols = sc.nextInt();

            char[][] grid = new char[rows][cols];

            for (int i = 0; i < rows; i++) {
                String line = sc.next();
                for (int j = 0; j < cols; j++) {
                    grid[i][j] = line.charAt(j);
                }
            }

            long[][] dp = new long[rows][cols];

            // В верхней левой клетке начинаем один путь
            dp[0][0] = 1;

            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    if (grid[i][j] == '#') {
                        dp[i][j] = 0;
                        continue;
                    }

                    if (i > 0) {
                        dp[i][j] += dp[i - 1][j]; // сверху
                    }
                    if (j > 0) {
                        dp[i][j] += dp[i][j - 1]; // слева
                    }
                }
            }

            System.out.println(dp[rows - 1][cols - 1]);
        }
    }
