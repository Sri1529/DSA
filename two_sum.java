import java.util.HashMap;

public class two_sum {
    public static void main(String[] args) 
    {
        HashMap <Integer,Integer> value = new HashMap<>();
       int[] arr = {2, 7, 11, 15};
       int target =9;

       for(int i =0;i<arr.length;i++)
       {
        int need = target - arr[i];

        if(value.containsKey(need)) {
            System.out.print(value.get(need)+" "+i);
        }
        value.put(arr[i], i);
       }
       
      

      
    }
}