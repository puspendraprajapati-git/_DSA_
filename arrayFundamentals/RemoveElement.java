public class RemoveElement {
    public static int removeElement(int num[],int val){
        int temp[]=new int[num.length];
        int count=0;
        for(int i=0;i<num.length;i++){
            if(num[i]!=val){
                temp[count]=num[i];
                count++;
            }
        }
        for(int i=0;i<num.length;i++){
            num[i]=temp[i];
        }
        return count;
    }

    public static void main(String[] args){
        int[] num={2,9,6,5,4,3,6};
        int k=removeElement(num,6);
        for(int i=0;i<k;i++){
            System.out.print(num[i]+" ");
        }
    }
}
