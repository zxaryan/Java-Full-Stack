//Stream API was introduced in Java 8. It allows you to process collections of data in a declarative way.

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.*;
class StreamAPI{
    static void main() {
//       ArrayList<Integer> al = new ArrayList<>();
//        al.add(5);
//        al.add(5);
//        al.add(5);
//        al.add(5);
       List<Integer> l = List.of(3,5,2,6,1);
//       l.stream().forEach(e->System.out.print(e));

        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(10, 15, 20, 40, 25, 30, 35, 40));
        ArrayList<String> strList = new ArrayList<>(Arrays.asList("Aryan", "Raj", "Mahendra"));

        int secondLargest = list.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElseThrow();

        Map<Boolean, List<Integer>> divideByEvenOdd = list.stream().collect(Collectors.partitioningBy(elem->(elem%2)==0));

        Optional<String> secondLargestString = strList.stream().max(Comparator.comparing(el -> el.length()));

        System.out.println(secondLargest);
        System.out.println(divideByEvenOdd);
        System.out.println(strList);
        System.out.println(secondLargestString);

        


    }
}