public class Practice2 {
    static boolean isPrime(int n){
       if (n<2)  return false;

       for (int i = 2; i < Math.sqrt(n); i++) {
         if (n%i==0) {
            return false;
         }
       }
       return true;
    }

    static boolean isPalindrome(int n){
        int rev = 0;
        int orig = n;
        while (n>0) {
            int lastDigit = n%10;
            rev = rev*10+lastDigit;
            n=n/10;
        }
        return rev==orig;
    }
    
    static boolean isArmstrong(int n){
        int arms = 0;
        int original = n;
        int count = String.valueOf(n).length();
        while (n>0) {
            int lastDigit = n%10;
            arms = arms+ (int)Math.pow(lastDigit, count);
            n=n/10;
        }
        return original==arms;
    }
    public static void main(String[] args) {

        int input = 153;

        boolean prime = isPrime(input);
        System.out.println(prime);

        boolean palindrome = isPalindrome(input);
        System.out.println(palindrome);

        boolean armstrongg = isArmstrong(input);
        System.out.println(armstrongg);
        
    }
}
