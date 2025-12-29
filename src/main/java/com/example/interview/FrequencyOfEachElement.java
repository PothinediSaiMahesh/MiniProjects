package com.example.interview;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FrequencyOfEachElement {

	public static void main(String[] args) {
		
       List<Integer> list =  Arrays.asList(1,2,3,4,5,6,6,3,3,3,2,2,1);
             Map<Integer,Long> map =list.stream()
                     .collect(Collectors.groupingBy(e->e,Collectors.counting()));
                     System.out.println(map);
                     
         String s = "Saimahesh";
       Map<Character,Long> map1 =   s.chars().mapToObj(c ->(char)c)
         .collect(Collectors.groupingBy(e -> e,Collectors.counting()));
       
       System.out.println(map1);
         
         
             
                     
                     

	}

}
