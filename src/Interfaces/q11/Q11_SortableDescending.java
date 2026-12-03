package Interfaces.q11;
import java.util.Arrays;

interface Sortable {
    void sort(int[] array);
}
class QuickSort implements Sortable {
    public void sort(int[] array) { quickSort(array, 0, array.length-1); }
    private void quickSort(int[] a, int low, int high) {
        if (low >= high) return;
        int pivot = a[high], i = low;
        for (int j = low; j < high; j++) {
            if (a[j] >= pivot) {
                int temp = a[i]; a[i] = a[j]; a[j] = temp;
                i++;
            }
        }
        int temp = a[i]; a[i] = a[high]; a[high] = temp;
        quickSort(a, low, i-1);
        quickSort(a, i+1, high);
    }
}
class MergeSort implements Sortable {
    public void sort(int[] array) { mergeSort(array, 0, array.length-1); }
    private void mergeSort(int[] a, int low, int high) {
        if (low >= high) return;
        int mid = low + (high-low)/2;
        mergeSort(a, low, mid);
        mergeSort(a, mid+1, high);
        int[] temp = new int[high-low+1];
        int i = low, j = mid+1, k = 0;
        while (i <= mid && j <= high) {
            if (a[i] >= a[j]) temp[k++] = a[i++];
            else temp[k++] = a[j++];
        }
        while (i <= mid) temp[k++] = a[i++];
        while (j <= high) temp[k++] = a[j++];
        System.arraycopy(temp, 0, a, low, temp.length);
    }
}
public class Q11_SortableDescending {
    public static void main(String[] args) {
        int[] a = {5, 2, 8, 1, 3};
        int[] b = a.clone();
        new QuickSort().sort(a);
        new MergeSort().sort(b);
        System.out.println("Quick sort: " + Arrays.toString(a));
        System.out.println("Merge sort: " + Arrays.toString(b));
    }
}
