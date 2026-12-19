
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s1 = sc.next();
        String s2 = sc.next();

        if (s1.length() != s2.length()) {
            System.out.println("NO");
            return;
        }

        HashMap<Character, Integer> map = new HashMap<>();

        // Count characters in first string
        for (char ch : s1.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Decrease frequency using second string
        for (char ch : s2.toCharArray()) {
            if (!map.containsKey(ch) || map.get(ch) == 0) {
                System.out.println("NO");
                return;
            }

            map.put(ch, map.get(ch) - 1);
        }

        System.out.println("YES");

        sc.close();
    }
}
