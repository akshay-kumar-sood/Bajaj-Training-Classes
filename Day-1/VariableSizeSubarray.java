// Approach : Variable Size Sliding Window

class Solution{

    public int maxLength(int[] arr, int k){

        int left = 0;
        int sum = 0;
        int ans = 0;

        for(int right = 0; right < arr.length; right++){

            sum += arr[right];

            while(sum > k){

                sum -= arr[left];
                left++;
            }

            ans = Math.max(ans, right - left + 1);
        }

        return ans;
    }
}

/*
Time Complexity : O(n)
Space Complexity : O(1)
*/