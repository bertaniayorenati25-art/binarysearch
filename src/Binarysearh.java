

public class Binarysearh {

    static int binarySearch(int[] data, int x) {
        int left = 0;
        int right = data.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (data[mid] == x)
                return mid;
            else if (data[mid] < x)
                left = mid + 1;
            else
                right = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] data = {2, 5, 8, 12, 16, 23, 38};
        int x = 23;

        int hasil = binarySearch(data, x);

        if (hasil != -1)
            System.out.println("Data ditemukan di index " + hasil);
        else
            System.out.println("Data tidak ditemukan");
    }
}
