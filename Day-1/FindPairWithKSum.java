// concept : 2 pointer

public class FindPairWithKSum {

    public static void main(String[] args) {

        int[] numbers = {1, 2, 3, 4, 6};
        int k = 6;

        int start = 0;
        int end = numbers.length - 1;

        boolean isPresent = false;

        
        while (start < end) {

            int currentSum = numbers[start] + numbers[end];

            if (currentSum == k) {
                isPresent = true;
                break;
            } 
            else if (currentSum < k) {
                start++;
            } 
            else {
                end--;
            }
        }

        System.out.println(isPresent);
    }
}
