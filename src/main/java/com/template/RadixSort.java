package com.template;

import java.util.Arrays;

public class RadixSort<T extends Comparable<T>> implements ISort<T> {
    @Override
    public void sort(T[] arr) {
        // Check if the array contains Integers, if not, throw exception or ignore
        if (arr.length == 0)
            return;

        if (!(arr[0] instanceof Integer)) {
            throw new UnsupportedOperationException("RadixSort only supports Integer arrays.");
        }

        Integer[] intArr = (Integer[]) arr;
        int max = getMax(intArr, intArr.length);

        for (int exp = 1; max / exp > 0; exp *= 10) {
            countSort(intArr, intArr.length, exp);
        }
    }

    private int getMax(Integer[] arr, int n) {
        int max = arr[0];
        for (int i = 1; i < n; i++)
            if (arr[i] > max)
                max = arr[i];
        return max;
    }

    private void countSort(Integer[] arr, int n, int exp) {
        int[] output = new int[n];
        int i;
        int[] count = new int[10];
        Arrays.fill(count, 0);

        for (i = 0; i < n; i++)
            count[(arr[i] / exp) % 10]++;

        for (i = 1; i < 10; i++)
            count[i] += count[i - 1];

        for (i = n - 1; i >= 0; i--) {
            output[count[(arr[i] / exp) % 10] - 1] = arr[i];
            count[(arr[i] / exp) % 10]--;
        }

        for (i = 0; i < n; i++)
            arr[i] = output[i];
    }
}
