class FindLargest{
    static void main(String[] args) {
        int[] arr = {3, 2, 7, 4, 5};
        int largest = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (largest<arr[i]){
                largest=arr[i];
            }
        }
        System.out.println(largest);
    }
}