package week3and4;
import java.util.*;

public class TransactionLogsSearch {

    static class Result {
        int index;
        int comparisons;

        Result(int index, int comparisons) {
            this.index = index;
            this.comparisons = comparisons;
        }
    }

    static Result linearFirst(String[] arr, String target) {
        int comps = 0;
        for (int i = 0; i < arr.length; i++) {
            comps++;
            if (arr[i].equals(target)) return new Result(i, comps);
        }
        return new Result(-1, comps);
    }

    static Result linearLast(String[] arr, String target) {
        int comps = 0;
        for (int i = arr.length - 1; i >= 0; i--) {
            comps++;
            if (arr[i].equals(target)) return new Result(i, comps);
        }
        return new Result(-1, comps);
    }

    static Result binarySearch(String[] arr, String target) {
        int low = 0, high = arr.length - 1;
        int comps = 0;

        while (low <= high) {
            int mid = (low + high) / 2;
            comps++;
            int cmp = arr[mid].compareTo(target);

            if (cmp == 0) return new Result(mid, comps);
            else if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }
        return new Result(-1, comps);
    }

    static int countOccurrences(String[] arr, String target) {
        int first = firstOccurrence(arr, target);
        if (first == -1) return 0;
        int last = lastOccurrence(arr, target);
        return last - first + 1;
    }

    static int firstOccurrence(String[] arr, String target) {
        int low = 0, high = arr.length - 1;
        int res = -1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int cmp = arr[mid].compareTo(target);

            if (cmp == 0) {
                res = mid;
                high = mid - 1;
            } else if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }
        return res;
    }

    static int lastOccurrence(String[] arr, String target) {
        int low = 0, high = arr.length - 1;
        int res = -1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int cmp = arr[mid].compareTo(target);

            if (cmp == 0) {
                res = mid;
                low = mid + 1;
            } else if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }
        return res;
    }

    public static void main(String[] args) {
        String[] logs = {"accA", "accB", "accB", "accC"};

        Result first = linearFirst(logs, "accB");
        Result last = linearLast(logs, "accB");

        System.out.println("Linear first: index=" + first.index + ", comps=" + first.comparisons);
        System.out.println("Linear last: index=" + last.index + ", comps=" + last.comparisons);

        Result binary = binarySearch(logs, "accB");
        int count = countOccurrences(logs, "accB");

        System.out.println("Binary: index=" + binary.index + ", comps=" + binary.comparisons);
        System.out.println("Count: " + count);
    }
}