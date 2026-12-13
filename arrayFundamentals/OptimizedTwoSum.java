import java.util.HashMap;
import java.util.Arrays;

public class OptimizedTwoSum {
    public static int[] twoSum(int num[],int target){
        HashMap<Integer , Integer> map= new HashMap<>();
        for(int i=0;i<num.length;i++){
            int complement= target- num[i];
            if(map.containsKey(complement)){
                return new int[]{
                    map.get(complement),i
                };
            }
            map.put(num[i],i);
        }
        return new int[]{};
    }
    public static void main(String[] args){
        int[] num={1,2,3,4,5,6,7};
        int []a=twoSum(num,9);
        System.out.println(Arrays.toString(a));
    }
}
