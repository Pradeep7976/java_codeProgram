package CodeCheif;

import java.util.*;

public class Starters {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
//        int t = 1;
        while (t-- > 0) {
            int n = scanner.nextInt();
            List<Integer> list = new ArrayList<>();
//            List<Integer> list = new ArrayList<>();
//            list.addAll(List.of(4, 4, 0, 1, 2, 2, 2));
            Map<Integer, Integer> mp = new HashMap<>();
//            int n = list.size();

            for (int i = 0; i < n; i++) {
//                int num = scanner.nextInt();
//                list.add(num);
                mp.put(list.get(i), mp.getOrDefault(list.get(i), 0) + 1);
            }
            boolean zero = false;
            int ans = 0;

            for (Map.Entry<Integer, Integer> entry : mp.entrySet()) {
                if (entry.getValue() > 1) {
                    zero = true;
                    ans += entry.getValue() % 2;
                } else {
                    ans++;
                }
            }
            if (zero && !mp.containsKey(0)) ans++;
            System.out.println(ans);
        }
        scanner.close();
    }
}
