import java.util.Arrays;

public class PlusOneOptimized {
    public static int[] plusOne(int num[]){
        for(int i=num.length-1;i>=0;i++){
            if(num[i]<9){
                num[i]=num[i]+1;
                return num;
            }
            num[i]=0;
        }
        int result[]=new int[num.length+1];
        result[0]=1;
        return result;
    }
    public static void main(String[] args){
        int num[]={1,2,3,4};
        int[] result=plusOne(num);
        System.out.println(Arrays.toString(result));
    }
}
