package com.daletou.calcu;

public class Sort {
    public static void sort(int[] x) {
        int temp;
        int compareLength = x.length - 1;
        for (int i = 0; i < compareLength; i++) {
            for (int j = 0; j < compareLength - i; j++) {
                if (x[j] > x[j + 1]) {
                    temp = x[j + 1];
                    x[j + 1] = x[j];
                    x[j] = temp;
                }
            }
        }
    }
    
    public static int[] findLittle(int[] x) {
        int[] temp = new int[5];
        int max = findMax(x);
        for (int j = 0; j < 5; j++) {
            for (int i = 1; i < x.length; i++) {
                if (x[temp[j]] > x[i]) {
                    temp[j] = i;
                }
            }
            x[temp[j]] = max;
        }
        for (int i = 0; i < temp.length; i++) {
            temp[i]++;
        }
        return temp;
    }
    
    public static int findMax(int[] x) {
        int temp = 0;
        
        for (int i = 1; i < x.length; i++) {
            if (x[temp] < x[i]) {
                temp = i;
            }
        }
        return x[temp];
    }
}
