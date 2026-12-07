class Solution {
    public int[] plusOne(int[] digits) {

        int i = digits.length - 1;
        int carry = 0;
        while(i >= 0) {
            if(digits[i] < 9) {
                digits[i] += 1;
                carry = 0;
                break;
            } else {
                digits[i] = 0;
                carry = 1;
            }
            i--;
        }
        if(carry == 1) {
            int [] result = new int[digits.length +1];
            result[0] = 1;
            return result;
        }
        return digits;
    }
}
