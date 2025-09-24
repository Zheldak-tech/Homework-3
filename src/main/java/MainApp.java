package kz.kaznu.kirill;

import java.util.Arrays;

import java.util.Scanner;

public static void main(String[] args) {
    Square(3);
    sumOfPositiveElements( {1, 2, 3}, {4, 5, 6});
    NullianArr( {1, 2, 3}, {4, 5, 6});
    findMax({1,2, 3},{4, 5 ,6});
}

public static void Square(int size) {
    Scanner scanner = new Scanner(System.in);
    int size = 0;
    size = scanner.nextin();
    for (int i = 0; i < size; i++) {
        System.out.println(*);
        for (int j = 0; j < size; j++) {
            System.out.println(\n);
        }
    }
}

public static void sumOfPositiveElements(int[][]) {
    int[][] matrix = new [3][4];
    int sum = 0;
    for (int i = 0; i < 3; i++) {
        for (int j = 0; j < 4; j++) {
            if (matrix[i][j] > 0) {
                sum++;
            }
        }
    }
}
public static void NullianArr(int [][]) {
    int arr = [1, 2, 3] [4, 5, 6];
    for (int i = 0; i < arr.length; i++) {
        for (int j = 0; j < arr.length; j++) {
            if (i == j) {
                arr[i] = 0;
            }
        }
    }
}
public static void  findMax(int[][] array) {
    int[][] array = new int[][];
    int max = array[0][0];
    for (int i = 0; i < array.length; i++) {
        for (int j = 0; j < array.length; j++) {
            if (max < array[i][j]) {
                max = array[i][j];
            }
        }
    }
}