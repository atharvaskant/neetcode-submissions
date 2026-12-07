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

        while(!set.contains(n)) {
            set.add(n);
            n = sumOfDigitSquares(n);
            if(n == 1) {
                return true;
            }
        }

        return false;
    }
}
