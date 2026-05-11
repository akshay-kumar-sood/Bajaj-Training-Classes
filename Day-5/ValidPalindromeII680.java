// Approach : Two Pointer

class Solution{

    public boolean validPalindrome(String str){

        int left = 0;
        int right = str.length() - 1;

        while(left < right){

            if(str.charAt(left) != str.charAt(right)){

                return check(str, left + 1, right) ||
                       check(str, left, right - 1);
            }

            left++;
            right--;
        }

        return true;
    }

    boolean check(String str, int left, int right){

        while(left < right){

            if(str.charAt(left) != str.charAt(right)){
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}

/*
Time Complexity : O(n)
Space Complexity : O(1)
*/