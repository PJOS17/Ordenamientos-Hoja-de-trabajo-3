package com.template;

public interface ISort<T extends Comparable<T>> {
    void sort(T[] arr);
}
