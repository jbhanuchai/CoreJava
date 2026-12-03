package Interfaces.q07;
import java.util.Arrays;

interface Sortable {
    void sort(int[] array);
}
class BubbleSort implements Sortable {
    public void sort(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = 0; j < array.length - i - 1; j++) {
                if (array[j] > array[j+1]) {
                    int temp = array[j];
                    array[j] = array[j+1];
                    array[j+1] = temp;
                }
            }
        }
    }
}
class SelectionSort implements Sortable {
    public void sort(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            int min = i;
            for (int j = i+1; j < array.length; j++) {
                if (array[j] < array[min]) min = j;
            }
            int temp = array[i];
            array[i] = array[min];
            array[min] = temp;
        }
    }
}
public class Q07_Sortable {
    public static void main(String[] args) {
        int[] a = {5, 2, 8, 1, 3};
        int[] b = a.clone();
        new BubbleSort().sort(a);
        new SelectionSort().sort(b);
        System.out.println("Bubble sort: " + Arrays.toString(a));
        System.out.println("Selection sort: " + Arrays.toString(b));
    }
}
