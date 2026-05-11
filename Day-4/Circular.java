// Approach : Array Rotation

class Solution{

    public void rotateArray(int[] arr, int k){

        int n = arr.length;

        k = k % n;

        reverse(arr, 0, n - 1);
        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
    }

    void reverse(int[] arr, int left, int right){

        while(left < right){

            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }
}

/*
Time Complexity : O(n)
Space Complexity : O(1)
*/