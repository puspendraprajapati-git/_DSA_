import java.util.Arrays;


class twoSum{

    public static int[] twoSumm(int[] nums, int target){
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]+nums[j]==target){
                    return new int[]{i,j};
                }
            }

        }
        return new int[]{-1,-1};
    }


    public static void main(String[] args){
        int[] nums={1,2,3,4,5,6,7};
        int a[]=twoSumm(nums,9);
        System.out.println(Arrays.toString(a));        
    }
}