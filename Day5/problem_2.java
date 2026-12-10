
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
        long count = 0;

        // Empty prefix
        map.put(0L, 1);

        for (int i = 0; i < n; i++) {

            prefixSum += arr[i];

            long required = prefixSum - k;

            if (map.containsKey(required)) {
                count += map.get(required);
            }

            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }

        System.out.println(count);

        sc.close();
    }
}
