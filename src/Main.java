public class Main {

    public static void heapify(int[] arr, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left] > arr[largest]) {
            largest = left;
        }

        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }

        if (largest != i) {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            heapify(arr, n, largest);
        }
    }

    public static void heapSort(int[] arr) {
        int n = arr.length;

        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        for (int i = n - 1; i > 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr, i, 0);
        }
    }

    public static void main(String[] args) {

        int[] deliveryTimes = {45, 20, 60, 10, 35, 50};

        System.out.println("Delivery Times Before Sorting:");
        for (int time : deliveryTimes) {
            System.out.print(time + " ");
        }

        heapSort(deliveryTimes);

        System.out.println("\n\nDelivery Times After Sorting (Ascending):");
        for (int time : deliveryTimes) {
            System.out.print(time + " ");
        }
    }
}