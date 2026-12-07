class Solution {
int sumOfDigitSquares(int num) {

        int sum = 0;

        while(num != 0) {
            int digit = num % 10;
            sum = sum + digit*digit;
            num = num/10;
        }
        return sum;

    }

    public boolean isHappy(int n) {

        Set<Integer> set = new HashSet<>();
        boolean result = true;

        while(true) {
            int sum = sumOfDigitSquares(n);
            if(sum == 1) {
                return true;
            }
            if(set.contains(sum)) {
                result = false;
                break;
            }
            set.add(sum);
            n = sum;
        }

        return result;
    }
}
