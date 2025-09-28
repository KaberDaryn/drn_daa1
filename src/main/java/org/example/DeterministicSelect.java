package org.example;
import java.util.ArrayList;
import java.util.Arrays;

public class DeterministicSelect {

    // Функция для нахождения медианы массива
    public static int deterministicSelect(int[] arr, int k) {
        if (arr.length <= 5) {
            Arrays.sort(arr);
            return arr[k];
        }

        // Разбиваем массив на группы по 5 элементов
        ArrayList<Integer> medians = new ArrayList<>();
        for (int i = 0; i < arr.length; i += 5) {
            int[] group = Arrays.copyOfRange(arr, i, Math.min(i + 5, arr.length));
            Arrays.sort(group);
            medians.add(group[group.length / 2]);
        }

        // Рекурсивно находим медиану медиан
        int pivot = deterministicSelect(medians.stream().mapToInt(i -> i).toArray(), medians.size() / 2);

        // Разделение массива по пивоту
        int[] left = new int[arr.length];
        int[] right = new int[arr.length];
        int leftCount = 0, rightCount = 0;

        for (int num : arr) {
            if (num < pivot) {
                left[leftCount++] = num;
            } else if (num > pivot) {
                right[rightCount++] = num;
            }
        }

        if (k < leftCount) {
            return deterministicSelect(Arrays.copyOfRange(left, 0, leftCount), k);
        } else if (k > leftCount) {
            return deterministicSelect(Arrays.copyOfRange(right, 0, rightCount), k - leftCount - 1);
        } else {
            return pivot;
        }
    }

    // Для проверки работы алгоритма
    public static void main(String[] args) {
        int[] arr = {38, 27, 43, 3, 9, 82, 10};
        int k = 3; // Индекс медианы
        System.out.println("Kth smallest element: " + deterministicSelect(arr, k));
    }
}
