package org.example;

import java.util.ArrayList;
import java.util.List;

public class max_consecutive_ones {
    public static void main(String [] args)
    {
        ArrayList<Integer> arr= new ArrayList<>(List.of(0,1,1,0,1,1,1,0,0,1,1,1,1,1));
        int []nums= arr.stream().mapToInt(i->i).toArray();

        solution obj= new solution();
        int maxOnes= obj.finalMaxConsecutiveOnes(nums);

        System.out.println("Maximum consecutive ones: " + maxOnes);
    }
}

class solution
{
 int finalMaxConsecutiveOnes(int[] nums)
 {
     int final_ans=0;
     int cur_ans=0;

     for(int num:nums)
     {
         if(num==0)
             cur_ans=0;
         else
             cur_ans+=1;

         final_ans=Math.max(cur_ans, final_ans);
     }
     return final_ans;
 }
}
