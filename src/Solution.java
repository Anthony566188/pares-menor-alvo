import java.util.List;

public class Solution {
    public int countPairs(List<Integer> nums, int target) {
        int pares = 0;

        for (int i = 0; i < nums.size(); i++) {
            pares += pares(i, nums, target);
        }

        return pares;
    }

    private int pares(int i, List<Integer> nums, int target) {
        int count = 0;
        for (int j = i + 1; j < nums.size(); j++) {
            if (i < j && nums.get(i) + nums.get(j) < target) {
                count++;
            }
        }
        return count;
    }
}
