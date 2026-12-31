// class Solution {
//     public int alternateDigitSum(int n) {
//         int sum=0;
//         int sign = 1;
        
//         while(n!=0){
//             int s = n%10;
//             sum+=sign*s;
//             sign = -sign;
//             n=n/10;
            
//         }
//         return sum;
//     }
// }
class Solution {
    public int alternateDigitSum(int n) {
        String digits = String.valueOf(n);
        int sum = 0;
        int sign = 1;

        for (int i = 0; i < digits.length(); i++) {
            sum += sign * (digits.charAt(i) - '0');
            sign = -sign;
        }

        return sum;
    }
}