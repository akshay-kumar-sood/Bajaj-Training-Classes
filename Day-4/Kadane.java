// Approach : Kadane Algorithm

class Solution{

    public int maxSubArray(int[] arr){

        int currentSum = 0;
        int maxSum = arr[0];

        for(int num : arr){

            currentSum += num;

            maxSum = Math.max(maxSum, currentSum);

            if(currentSum < 0){
                currentSum = 0;
            }
        }

        return maxSum;
    }
}

/*
Time Complexity : O(n)
Space Complexity : O(1)
*/