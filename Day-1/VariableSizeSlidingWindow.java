// Approach : Variable Size Sliding Window

class Solution{

    public int longestSubarray(int[] arr, int k){

        int left = 0;
        int sum = 0;
        int maxLen = 0;

        for(int right = 0; right < arr.length; right++){

            sum += arr[right];

            while(sum > k){

                sum -= arr[left];
                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}

/*
Time Complexity : O(n)
Space Complexity : O(1)
*/