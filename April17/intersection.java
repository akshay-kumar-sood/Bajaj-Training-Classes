// Approach : HashSet

import java.util.*;

class Solution {

    public int[] intersection(int[] first, int[] second) {

        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> result = new HashSet<>();

        for (int num : first) {
            set.add(num);
        }

        for (int num : second) {

            if (set.contains(num)) {
                result.add(num);
            }
        }

        int[] answer = new int[result.size()];

        int index = 0;

        for (int num : result) {
            answer[index++] = num;
        }

        return answer;
    }
}