package sharu;

import java.io.*;
import java.util.*;

class ThirdFunction {
    private static final int MOD = 998244353;

    public static long calc(int N, int D, List<Integer> p, List<Integer> q) {
        // dp[current_cost_p][current_cost_q] stores the number of ways
        long[][] dp = new long[D + 1][D + 1];

        // Base case: 0 dimensions, 0 cost for both
        dp[0][0] = 1;

        // Precompute the contributions for each dimension
        // contributionsForDim[i] will store a list of {costP_dim, costQ_dim, count} for dimension i
        List<List<int[]>> contributionsForDim = new ArrayList<>(N);

        for (int i = 0; i < N; i++) {
            int pi = p.get(i);
            int qi = q.get(i);

            // Determine the relevant range for r_i
            // r_i must satisfy |r_i - pi| <= D and |r_i - qi| <= D
            int r_min = Math.max(pi - D, qi - D);
            int r_max = Math.min(pi + D, qi + D);

            Map<String, Integer> currentDimContributionsMap = new HashMap<>();

            for (int r_val = r_min; r_val <= r_max; r_val++) {
                int costP_dim = Math.abs(r_val - pi);
                int costQ_dim = Math.abs(r_val - qi);

                // Only consider costs that are individually within D.
                // This check is implicitly handled by r_min/r_max, but good to be explicit
                // if the bounds for r_val were wider.
                if (costP_dim <= D && costQ_dim <= D) {
                    String key = costP_dim + "," + costQ_dim;
                    currentDimContributionsMap.put(key, currentDimContributionsMap.getOrDefault(key, 0) + 1);
                }
            }

            List<int[]> currentDimContributionsList = new ArrayList<>();
            for (Map.Entry<String, Integer> entry : currentDimContributionsMap.entrySet()) {
                String[] parts = entry.getKey().split(",");
                int costP_dim = Integer.parseInt(parts[0]);
                int costQ_dim = Integer.parseInt(parts[1]);
                int count = entry.getValue();
                currentDimContributionsList.add(new int[]{costP_dim, costQ_dim, count});
            }
            contributionsForDim.add(currentDimContributionsList);
        }

        // Now perform the DP transitions using the precomputed contributions
        for (int i = 0; i < N; i++) {
            long[][] newDp = new long[D + 1][D + 1];
            List<int[]> currentDimContributions = contributionsForDim.get(i);

            for (int prevCostP = 0; prevCostP <= D; prevCostP++) {
                for (int prevCostQ = 0; prevCostQ <= D; prevCostQ++) {
                    if (dp[prevCostP][prevCostQ] == 0) {
                        continue;
                    }

                    // Iterate through the precomputed distinct (costP, costQ) pairs for this dimension
                    for (int[] contribution : currentDimContributions) {
                        int costP_dim = contribution[0];
                        int costQ_dim = contribution[1];
                        int count = contribution[2];

                        if (prevCostP + costP_dim <= D && prevCostQ + costQ_dim <= D) {
                            newDp[prevCostP + costP_dim][prevCostQ + costQ_dim] =
                                    (newDp[prevCostP + costP_dim][prevCostQ + costQ_dim] + dp[prevCostP][prevCostQ] * count) % MOD;
                        }
                    }
                }
            }
            dp = newDp;
        }

        long totalSettlements = 0;
        for (int costP = 0; costP <= D; costP++) {
            for (int costQ = 0; costQ <= D; costQ++) {
                totalSettlements = (totalSettlements + dp[costP][costQ]) % MOD;
            }
        }

        return totalSettlements;
    }

    // A main method for local testing if needed
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int N = Integer.parseInt(scan.nextLine().trim());
        int D = Integer.parseInt(scan.nextLine().trim());

        List<Integer> p = new ArrayList<>(N);
        for (int i = 0; i < N; i++) {
            p.add(Integer.parseInt(scan.nextLine().trim()));
        }

        List<Integer> q = new ArrayList<>(N);
        for (int i = 0; i < N; i++) {
            q.add(Integer.parseInt(scan.nextLine().trim()));
        }

        System.out.println(calc(N, D, p, q));
        scan.close();
    }
}