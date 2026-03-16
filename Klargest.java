 import java.util.*;
public class Klargest
{
   
    


    public static int findKthLargest(ArrayList<Integer> nums, int k) {

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(int num : nums)
        {
            pq.add(num);

            if(pq.size() > k)
            {
                pq.poll();
            }
        }

        return pq.peek();
    }

    public static void main(String[] args)
    {
        ArrayList<Integer> nums = new ArrayList<>();

        nums.add(3);
        nums.add(2);
        nums.add(1);
        nums.add(5);
        nums.add(6);
        nums.add(4);

        int k = 2;

        System.out.println(findKthLargest(nums, k));
    }
}
