package com.template;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Random;

class SortTest {

    private Integer[] generateRandomArray(int size) {
        Random rand = new Random();
        Integer[] arr = new Integer[size];
        for (int i = 0; i < size; i++) {
            arr[i] = rand.nextInt(1000);
        }
        return arr;
    }

    private void testSort(ISort<Integer> sorter) {
        Integer[] arr = generateRandomArray(100);
        Integer[] expected = Arrays.copyOf(arr, arr.length);
        Arrays.sort(expected);

        sorter.sort(arr);

        assertArrayEquals(expected, arr, "Array should be sorted");
    }

    @Test
    void testGnomeSort() {
        testSort(new GnomeSort<>());
    }

    @Test
    void testMergeSort() {
        testSort(new MergeSort<>());
    }

    @Test
    void testQuickSort() {
        testSort(new QuickSort<>());
    }

    @Test
    void testRadixSort() {
        testSort(new RadixSort<>());
    }

    @Test
    void testSelectionSort() {
        testSort(new SelectionSort<>());
    }
    
    @Test
    void testEmptyArray() {
        ISort<Integer>[] sorters = new ISort[]{
            new GnomeSort<>(),
            new MergeSort<>(),
            new QuickSort<>(),
            new RadixSort<>(),
            new SelectionSort<>()
        };
        
        for (ISort<Integer> sorter : sorters) {
            Integer[] arr = new Integer[0];
            sorter.sort(arr);
            assertEquals(0, arr.length);
        }
    }
}
