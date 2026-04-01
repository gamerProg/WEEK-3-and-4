package week3and4;
import java.util.*;

class Client {
    String name;
    int riskScore;
    double accountBalance;

    Client(String name, int riskScore, double accountBalance) {
        this.name = name;
        this.riskScore = riskScore;
        this.accountBalance = accountBalance;
    }

    public String toString() {
        return name + ":" + riskScore;
    }
}

public class RiskScoringRanking {

    static int bubbleSort(Client[] arr) {
        int n = arr.length;
        int swaps = 0;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].riskScore > arr[j + 1].riskScore) {
                    Client temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swaps++;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
        return swaps;
    }

    static void insertionSort(Client[] arr) {
        for (int i = 1; i < arr.length; i++) {
            Client key = arr[i];
            int j = i - 1;
            while (j >= 0 && (
                    arr[j].riskScore < key.riskScore ||
                            (arr[j].riskScore == key.riskScore &&
                                    arr[j].accountBalance < key.accountBalance)
            )) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    static List<Client> topK(Client[] arr, int k) {
        List<Client> res = new ArrayList<>();
        for (int i = 0; i < Math.min(k, arr.length); i++) {
            res.add(arr[i]);
        }
        return res;
    }

    public static void main(String[] args) {
        Client[] clients = {
                new Client("clientC", 80, 5000),
                new Client("clientA", 20, 3000),
                new Client("clientB", 50, 4000)
        };

        Client[] bubbleArr = Arrays.copyOf(clients, clients.length);
        int swaps = bubbleSort(bubbleArr);
        System.out.println("Bubble (asc): " + Arrays.toString(bubbleArr));
        System.out.println("Swaps: " + swaps);

        Client[] insertionArr = Arrays.copyOf(clients, clients.length);
        insertionSort(insertionArr);
        System.out.println("Insertion (desc): " + Arrays.toString(insertionArr));

        List<Client> top = topK(insertionArr, 10);
        System.out.println("Top risks: " + top);
    }
}