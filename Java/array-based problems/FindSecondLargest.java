
import java.util.*;

class FindSecondLargest{
    static void main() {
        int[] arr = {1,2,3,4,5,6,6,7,7};

        int slow = 0;
        int fast = 1;

        for(int i : arr){
            if( arr[slow] < arr[fast] ){
                slow = fast;
                fast = arr[fast];
            }
        }

        System.out.println(arr[slow]);

    }
}

