package week3and4;
import java.util.*;

public class RiskBands {

    static class Result {
        int index;
        int comparisons;

        Result(int index, int comparisons) {
            this.index = index;
            this.comparisons = comparisons;
        }
    }

    static Result linearSearch(int[] arr, int target) {
        int comps = 0;
        for (int i = 0; i < arr.length; i++) {
            comps++;
            if (arr[i] == target) return new Result(i, comps);
        }
        return new Result(-1, comps);
    }

    static int insertionPoint(int[] arr, int target) {
        int low = 0, high = arr.length;
        while (low < high) {
            int mid = (low + high) / 2;
            if (arr[mid] < target) low = mid + 1;
            else high = mid;
        }
        return low;
    }

    static int floor(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        int res = -1;

        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] <= target) {
                res = arr[mid];
                low = mid + 1;
            } else high = mid - 1;
        }
        return res;
    }

    static int ceiling(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        int res = -1;

        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] >= target) {
                res = arr[mid];
                high = mid - 1;
            } else low = mid + 1;
        }
        return res;
    }

    public static void main(String[] args) {
        int[] risks = {10, 25, 50, 100};

        Result linear = linearSearch(risks, 30);
        System.out.println("Linear: index=" + linear.index + ", comps=" + linear.comparisons);

        int insert = insertionPoint(risks, 30);
        System.out.println("Insertion index: " + insert);

        int f = floor(risks, 30);
        int c = ceiling(risks, 30);

        System.out.println("Floor: " + f);
        System.out.println("Ceiling: " + c);
    }
}