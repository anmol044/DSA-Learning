class Solution {
    public int sumOfDigits(int n) {
        // code here
        // int sum = 0;
        
        // while(n > 0){
        // int digit = n%10;
        // sum += digit;
        // n /= 10;
        // }
        // return sum;
        
if (n == 0) {
            return 0;
        }

        return (n % 10) + sumOfDigits(n / 10);
    }
}