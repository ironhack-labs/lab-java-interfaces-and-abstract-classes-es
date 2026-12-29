package com.ironhack.intlist;

/** Starts with a length of 20 and doubles when full (20 becomes 40). */
public class IntVector implements IntList {
    private static final int DEFAULT_CAPACITY = 20;

    private int[] numbers = new int[DEFAULT_CAPACITY];
    private int size = 0;

    @Override
    public void add(int number) {
        if (size == numbers.length) {
            int[] bigger = new int[numbers.length * 2];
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
