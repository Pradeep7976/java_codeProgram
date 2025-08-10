package CodeCheif;

import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        while (T-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();
            String t = sc.next();

            int s1 = 0, t1 = 0;
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == '1') s1++;
                if (t.charAt(i) == '1') t1++;
            }

            boolean canConvert = true;
            for (int i = 0; i < n; i++) {
                if (t.charAt(i) == '1' && s.charAt(i) == '0') {
                    canConvert = false;
                    break;
                }
            }

            if (canConvert && s1 >= t1 && (s1 - t1) % 2 == 0) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
