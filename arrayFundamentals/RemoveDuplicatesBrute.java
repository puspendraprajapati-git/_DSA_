import java.util.Arrays;

public class RemoveDuplicatesBrute {
    public static int removeDuplicate(int nums[]){
        int count=0;
        int n=nums.length;
        if(n==0){
            return 0;
        }
        int [] temp=new int[n];

        for(int i=0;i<n;i++){
            if(i==0 || nums[i] != nums[i-1]){
                temp[count]=nums[i];
                count++;
            }
        }

        for(int i=0;i<count;i++){
            nums[i]= temp[i];
        }

        return count;
    }

    public static void main(String[] args){
        int [] nums={1,2,3,4,5,6,8,7,7,7,8};

        removeDuplicate(nums);
        System.out.println(Arrays.toString(nums));
        
    }
}
