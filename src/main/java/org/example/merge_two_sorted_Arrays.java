package org.example;

import java.util.ArrayList;
import java.util.Arrays;

public class merge_two_sorted_Arrays
{
    public static void main(String [] args)
    {
        int [] nums1={1,5,6,10,0,0,0,0};
        int [] nums2={2,2,3,5};
        int m= 4;
        int n=nums2.length;

        logic obj=new logic();
         obj.merging(nums1,nums2,m,n);

        System.out.println("Merged Array Is:"+ Arrays.toString(nums1));
    }
}
class logic
{
    void merging(int [] nums1, int []nums2,int m, int n)
    {
        ArrayList<Integer> arr= new ArrayList<>();

        int i=0,j=0;

        while(i<m && j<n)
        {
            if(nums1[i]<nums2[j])
            {
                arr.add(nums1[i]);
                i++;
            }
            else
            {
                arr.add(nums2[j]);
                j++;
            }
        }
        while(i<m)
        {
            arr.add(nums1[i]);
            i++;
        }
        while(j<n)
        {
            arr.add(nums2[j]);
            j++;
        }
        for(int id=0; id<m+n;id++)
        {
            nums1[id]=arr.get(id);
        }

    }
}
