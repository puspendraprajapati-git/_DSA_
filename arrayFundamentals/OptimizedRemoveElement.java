import java.util.Arrays;

public class OptimizedRemoveElement {

    public static int removeDuplicate(int num[],int val){
        int k=0;
        for(int i=0;i<num.length;i++){
            if(num[i]!=val){
                num[k]=num[i];
                k++;
            }
        }
        return k;
    }

    public static void main(String[] args){
        int num[]={1,2,3,4,5,6,6,7,8,8};
       int k= removeDuplicate(num, 6);
        for(int i=0;i<k;i++){
        System.out.print(num[i]+" ");


        }

    }
}
