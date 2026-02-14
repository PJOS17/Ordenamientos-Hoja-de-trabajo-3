package com.template;

import java.io.IOException;
import java.util.Arrays;

public class Main {
    private static final int MAX_SIZE = 3000;
    private static final int[] SIZES = { 10, 100, 500, 1000, 2000, 3000 };
    private static final int RUNS = 2;

    public static void main(String[] args) {
        try {
            // Generate max data once
            DataGenerator.generate(MAX_SIZE);
            Integer[] allData = DataGenerator.read();

            ISort<Integer>[] sorters = new ISort[] {
                    new GnomeSort<>(),
                    new MergeSort<>(),
                    new QuickSort<>(),
                    new RadixSort<>(),
                    new SelectionSort<>()
            };

            String[] names = {
                    "Gnome Sort",
                    "Merge Sort",
                    "Quick Sort",
                    "Radix Sort",
                    "Selection Sort"
            };

            System.out.println("Algorithm,Size,State,Time(ns)");

            for (int i = 0; i < sorters.length; i++) {
                ISort<Integer> sorter = (ISort<Integer>) sorters[i];
                String name = names[i];

                for (int size : SIZES) {
                    for (int run = 0; run < RUNS; run++) {
                        // Unsorted
                        Integer[] data = Arrays.copyOf(allData, size);
                        long start = System.nanoTime();
                        sorter.sort(data);
                        long end = System.nanoTime();
                        System.out.println(name + "," + size + ",Unsorted," + (end - start));

                        // Sorted (using the already sorted 'data' array)
                        start = System.nanoTime();
                        sorter.sort(data);
                        end = System.nanoTime();
                        System.out.println(name + "," + size + ",Sorted," + (end - start));
                    }
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
