import java.util.HashSet;
import java.util.Set;

/**
 * LongestSubstring
 */
public class LongestSubstring {

    public static int longestSubstring(String str){
        int left = 0;
        int right;
        int maxLength = 0;
        Set <Character> set = new HashSet<>();
        for (right = 0; right < str.length(); right++) {
            char curr = str.charAt(right);
            while(set.contains(curr)){
                set.remove(str.charAt(left));
                left++;
            }
            set.add(curr);
            maxLength = Math.max(maxLength, right-left+1);
        }
        return maxLength;
    }

    public static void main(String[] args) {
        String str = "abcabcbb";
        int result = longestSubstring(str);
        System.out.println(result);
    }
}