import java.util.*;
class ReverseArray{
    static void main() {
        int[] arr = {1, 2, 3, 4, 5};
        /*List<Integer> list = new LinkedList<>();
        for (int i = arr.length-1; i >= 0 ; i--) {
           list.add(arr[i]);
        }
        System.out.println(list);*/
        int left = 0; int right = arr.length-1;
        while (left<right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        System.out.println(Arrays.toString(arr));
    }
}