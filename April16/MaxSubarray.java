// Approach : Kadane Algorithm

class Solution {

    public int maxSubArray(int[] arr) {

        int current = 0;
        int answer = arr[0];

        for (int num : arr) {

            current += num;

            answer = Math.max(answer, current);

            if (current < 0) {
                current = 0;
            }
        }

        return answer;
    }
}