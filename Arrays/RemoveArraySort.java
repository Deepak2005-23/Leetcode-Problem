
public class RemoveArraySort {
    public static void main(String[] args){
        int[] num = {0,0,1,1,1,2,2,3,3,4};
        int j = 0;

        for(int i=1;i<num.length;i++){
            
            if(num[j]!=num[i]){
                j++;
                num[j]=num[i];
            }
        }
        System.out.print(j);
    }
}
