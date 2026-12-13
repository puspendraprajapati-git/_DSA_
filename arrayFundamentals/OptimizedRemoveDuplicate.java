import java.util.*;

public class OptimizedRemoveDuplicate {
    public static int removeDuplicate(int nums[]){
        if(nums.length==0){
            return 0;
        }
        int i=0;

        for(int j=1;j<nums.length;j++){
            if(nums[j]!=nums[i]){
                i++;
                nums[i]=nums[j];
            }
        }
        return i+1;
    }

    public static void main(String[] args){
        int nums[]={1,2,2,2,3,4,5,5,8};

        int k=removeDuplicate(nums);
        
        // System.out.println(Arrays.toString(nums));

        for(int i=0;i<k;i++){
           System.out.print(nums[i]+" ");

        }
    }
}
