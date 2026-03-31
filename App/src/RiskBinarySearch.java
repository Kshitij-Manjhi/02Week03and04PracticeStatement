import java.util.*;

// ---------------- PROBLEM 6 ----------------
public class RiskBinarySearch {

    static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++)
            if (arr[i] == target) return i;
        return -1;
    }

    static int floor(int[] arr, int target) {
        int res = -1, l = 0, h = arr.length - 1;

        while (l <= h) {
            int m = (l + h) / 2;
            if (arr[m] <= target) {
                res = arr[m];
                l = m + 1;
            } else h = m - 1;
        }
        return res;
    }

    static int ceiling(int[] arr, int target) {
        int res = -1, l = 0, h = arr.length - 1;

        while (l <= h) {
            int m = (l + h) / 2;
            if (arr[m] >= target) {
                res = arr[m];
                h = m - 1;
            } else l = m + 1;
        }
        return res;
    }

    static int insertionPoint(int[] arr, int target) {
        int l = 0, h = arr.length;

        while (l < h) {
            int m = (l + h) / 2;
            if (arr[m] < target) l = m + 1;
            else h = m;
        }
        return l;
    }

    public static void main(String[] args) {
        int[] risks = {10, 25, 50, 100};

        System.out.println(linearSearch(risks, 30));
        System.out.println(floor(risks, 30));
        System.out.println(ceiling(risks, 30));
        System.out.println(insertionPoint(risks, 30));
    }
}