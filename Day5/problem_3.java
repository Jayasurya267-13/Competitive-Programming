
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        long[] arr = new long[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextLong();
        }

        long k = sc.nextLong();

        HashMap<Long, Integer> map = new HashMap<>();

        long prefixSum = 0;
        int maxLength = 0;

        // Handle subarrays starting at index 0
        map.put(0L, -1);

        for (int i = 0; i < n; i++) {

            prefixSum += arr[i];

            long required = prefixSum - k;

            if (map.containsKey(required)) {
                int length = i - map.get(required);
                maxLength = Math.max(maxLength, length);
            }

            // Store only the first occurrence
            if (!map.containsKey(prefixSum)) {
                map.put(prefixSum, i);
            }
        }

        System.out.println(maxLength);

        sc.close();
    }
}
