package org.example;

import java.util.Random;

public class QuickSort {

    private static Random rand = new Random();

    public static void quickSort(int[] arr) {
        quickSort(arr, 0, arr.length - 1);
    }

    private static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            // Рандомизируем выбор пивота
            int pivotIndex = rand.nextInt(high - low + 1) + low;
            int pivot = arr[pivotIndex];
            // Перемещаем пивот в конец массива
            swap(arr, pivotIndex, high);

            int partitionIndex = partition(arr, low, high, pivot);

            // Рекурсия на меньшую часть массива
            quickSort(arr, low, partitionIndex - 1);
            // Итерация на большую часть массива
            quickSort(arr, partitionIndex + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high, int pivot) {
        int i = low - 1;
        for (int j = low; j <= high - 1; j++) {
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // Для проверки работы алгоритма
    public static void main(String[] args) {
        int[] arr = {38, 27, 43, 3, 9, 82, 10};
        quickSort(arr);
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
