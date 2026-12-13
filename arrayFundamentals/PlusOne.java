public class PlusOne {
    public static int[] plusOne(int[] digits){
        long num=0;
        for(int i=0;i<digits.length;i++){
            num=num*10+digits[i];
        }
        num=num+1;

        String str=String.valueOf(num);

        int[] result= new int[str.length()];

        for(int i=0;i<str.length();i++){
            result[i]=str.charAt(i)-'0';
        }
        return result;
    }
    public static void main(String[] args){
        int nums[]={1,2,3,4};
        int result[]=plusOne(nums);
        
    }   
}
