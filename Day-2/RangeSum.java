// Approach : Prefix Sum

class Solution{

    public int rangeSum(int[] arr, int left, int right){

        int n = arr.length;

        int[] prefix = new int[n];

        prefix[0] = arr[0];

        for(int i = 1; i < n; i++){
            prefix[i] = prefix[i - 1] + arr[i];
        }

        if(left == 0){
            return prefix[right];
        }

        return prefix[right] - prefix[left - 1];
    }
}

/*
Time Complexity : O(n)
Space Complexity : O(n)
*/