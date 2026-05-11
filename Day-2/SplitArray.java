// Approach : Prefix Sum

class Solution{

    public boolean canSplit(int[] arr){

        int total = 0;

        for(int num : arr){
            total += num;
        }

        if(total % 3 != 0){
            return false;
        }

        int target = total / 3;

        int sum = 0;
        int parts = 0;

        for(int i = 0; i < arr.length; i++){

            sum += arr[i];

            if(sum == target){

                parts++;
                sum = 0;
            }
        }

        return parts >= 3;
    }
}

/*
Time Complexity : O(n)
Space Complexity : O(1)
*/