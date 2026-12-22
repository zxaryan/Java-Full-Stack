/**
 * Prime number > which don't devide by any number expect itself or 1 example: 13, 19
 */
public class Practice {

    static boolean isPrime(int n){
        if (n<=1) {
            return false;
        }
        // for (int i = 2; i*i <= n; i++) {
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n%i==0) {
                return false; 
            }
        }
       return true;
    }

    static long factorial(int n){
       long fact=1;
       for (int i = 1; i <= n; i++) {
          fact=fact*i;
       }
       return fact;
    }

    static int reverseNumber(int n){
      int rev = 0;
      while (n>0) {
        int lastDigit = n%10;
        rev = rev*10+lastDigit;
        n=n/10;
      }
      return rev;
    }
    
    static boolean isPalindrome(int n){
        int original = n;
        int reverse = 0;
        while (n>0) {
          int lastDigit = n%10;
          reverse = reverse*10+lastDigit;
          n=n/10;
        }
        if (original==reverse) {
            return true;
        }

        return false;
    }
    
    static boolean isArmstrong(int n){
        int arms = 0;
        int count = String.valueOf(n).length();
        int orig = n;
        while (n>0) {
         int lDigit = n%10;
         arms = arms + (int) Math.pow(lDigit, count);
         n=n/10;
       }
       return orig==arms;
    }
    public static void main(String[] args) {
        int x=11;
        boolean result= isPrime(x);
        System.out.println(result);

        int f=5;
        long res= factorial(f);
        System.out.println(res);

        int r=19243221;
        int rev= reverseNumber(r);
        System.out.println(rev);

        int p=1221;
        boolean ans = isPalindrome(p);
        System.out.println(ans);

        int a=153;
        boolean arm= isArmstrong(a);
        System.out.println(arm);
    }
}