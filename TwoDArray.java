package com.jspider.Linkedlist;

import java.util.Arrays;

public class TwoDArray {
    int a[][] = null;

    public TwoDArray(int rowSize, int colSize) {
        a = new int[rowSize][colSize];

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                a[i][j] = Integer.MAX_VALUE;
            }
        }
        System.out.println(Arrays.deepToString(a));
    }

    // add
    public void add(int row, int col, int element) {
        try {
            if (a[row][col] == Integer.MAX_VALUE) {
                a[row][col] = element;
                System.out.println("Data has been stored");
            } else {
                System.out.println("Cell already occupied");
            }
        } catch (Exception e) {
            System.out.println("Invalid index");
        }
    }

    // traverse
    public void traverse() {
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }

    // search
    public void search(int elementToSearch) {
        boolean found = false;

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                if (a[i][j] == elementToSearch) {
                    System.out.println("Element found at index: " + i + "," + j);
                    found = true;
                    return;
                }
            }
        }

        if (!found) {
            System.out.println("Element not found");
        }
    }

    // remove
    public void remove(int row, int col) {
        try {
            a[row][col] = Integer.MAX_VALUE;
            System.out.println("Element removed");
        } catch (Exception e) {
            System.out.println("Invalid index");
        }
    }

    // get
    public void get(int row, int col) {
        System.out.println(a[row][col]);
    }

    // set
    public void set(int row, int col, int element) {
        a[row][col] = element;
        System.out.println("Data updated");
    }

    // size
    public void size() {
        int totalSize = a.length * a[0].length;
        System.out.println("Size: " + totalSize);
    }

    // isEmpty
    public void isEmpty() {
        boolean empty = true;

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                if (a[i][j] != Integer.MAX_VALUE) {
                    empty = false;
                    break;
                }
            }
        }

        System.out.println("Is Empty: " + empty);
    }

    public static void main(String[] args) {
        TwoDArray t = new TwoDArray(2, 2);

        t.add(0, 1, 30);
        t.traverse();

        t.search(30);
        t.get(0, 1);

        t.size();
        t.isEmpty();

        t.remove(0, 1);
        t.isEmpty();
    }
}