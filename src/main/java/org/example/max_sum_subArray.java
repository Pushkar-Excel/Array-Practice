package org.example;

import java.util.Scanner;

public class max_sum_subArray
{
    public static void main(String[] args)
    {
        Scanner sc= new Scanner(System.in);
        int N= sc.nextInt();
        int [] arr= new int[N];
        for(int i=0;i<N;i++)
        {
            arr[i]=sc.nextInt();
        }
        for(int j=0;j<N;j++)
        {
            System.out.print(arr[j]+" ");
        }

        answer obj= new answer();
        int final_ans=obj.max_sumSubArray(arr,N);
        System.out.println(final_ans);


    }
}
class answer
{
    int max_sumSubArray(int [] arr, int N)
    {
        int max_sum=0;
        int cur_sum=0;
        int k=2;

        for(int i=0;i<k;i++)
        {
            cur_sum+=arr[i];
        }

        for(int st=1, en=k; st<N && en<N;st++,en++)
        {
            cur_sum-=arr[st-1];

            cur_sum+=arr[en];

            max_sum=Math.max(cur_sum,max_sum);

        }

        return max_sum;
    }

}
