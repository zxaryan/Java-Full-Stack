package zxaryan.java.restapi;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

 class DsaLearn {

    @Test
     void test() {
        int[] arr = {14,12, 35, 1, 10, 34, 1};

        int secondLargest = 0;
        int largest = 0;

        for(int i : arr){
            if(i>largest){
                secondLargest = largest;
                largest = i;
            }else if (i > secondLargest && i < largest) {
                secondLargest = i;
            }
        }
        System.out.print(secondLargest);
        Assertions.assertEquals(34,secondLargest);

    }
}
