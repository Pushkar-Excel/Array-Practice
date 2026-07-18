package org.example;

import java.util.ArrayList;
import java.util.List;

public class max_Cons_ones_in_array
{
    public static void main(String [] args)
    {
        ArrayList<Integer> arr= new ArrayList<>(List.of(0,1,1,0,1,1,1,1,1,1,0,1,1,1,1,0));
        int [] nums= arr.stream().mapToInt(i->i).toArray();

        solutions obj= new solutions();
        int maxOnes=obj.con_ones(nums);
        System.out.println("Maximum number of ones in an  array ara:-"+ maxOnes);


    }
}
class solutions
{
    public int con_ones(int []nums)
    {
        int final_ans=0;
        int cur_ans=0;

        for(int num: nums)
        {
            if(num==0)
                cur_ans=0;
            else
                cur_ans+=1;

            final_ans=Math.max(final_ans,cur_ans);

        }
//        System.out.println("Maximum consecutive one's in an array ara:-"+ final_ans);
        return final_ans;
    }

}
