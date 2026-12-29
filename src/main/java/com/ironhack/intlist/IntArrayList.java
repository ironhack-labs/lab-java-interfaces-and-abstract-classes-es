package com.ironhack.intlist;

/** Starts with a length of 10 and grows by 50% when full (10 becomes 15). */
public class IntArrayList implements IntList {
    private static final int DEFAULT_CAPACITY = 10;

    private int[] numbers = new int[DEFAULT_CAPACITY];
    private int size = 0;

    @Override
    public void add(int number) {
        if (size == numbers.length) {
            int newLength = numbers.length + numbers.length / 2;
            int[] bigger = new int[newLength];
            System.arraycopy(numbers, 0, bigger, 0, size);
            numbers = bigger;
        }
        numbers[size++] = number;
    }

    @Override
    public int get(int id) {
        if (id < 0 || id >= size) {
            throw new IndexOutOfBoundsException("Index " + id + " is out of bounds for size " + size);
        }
        return numbers[id];
    }

    public int size() {
        return size;
    }

    public int capacity() {
        return numbers.length;
    }
}
