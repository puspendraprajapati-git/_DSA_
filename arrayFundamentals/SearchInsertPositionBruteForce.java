public class SearchInsertPositionBruteForce {
    public static int searchAndInsert(int nums[],int target){
        for(int i=0;i<nums.length;i++){
            if(nums[i]>=target){
                return i;
            }
        }
        return nums.length;
    }
    public static void main(String[] args){
        int nums[]={1,2,4,5,6,7,8,9,11};
        int target=10;
        int pos=searchAndInsert(nums, target);
        System.out.println(pos);
    }
}
