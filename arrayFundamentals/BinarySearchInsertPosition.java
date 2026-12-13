public class BinarySearchInsertPosition {
    public static int searchInsert(int nums[],int target){
        int low=0;
        int high=nums.length-1;

        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]==target){
                return mid;
            }
            else if(nums[mid]<target){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return low;
    }
    public static void main(String[] args){
        int num[]={1,2,4,5,6,7,8,10};
        int pos=searchInsert(num, 9);
        System.out.println(pos);
        
    }
}
