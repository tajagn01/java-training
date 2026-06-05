package arrays;

public class Gptriplets {
    public static void triplets(int[] arr,int n){
        System.out.println("Geometric truplets for the following are: ");
          for (int j = 1; j < n - 1; j++) {
            int i = j - 1;
            while (i >= 0) {
                int k = j + 1;
                while(k < n){
                    if(arr[j] * arr[j] == arr[i] * arr[k]){
                        System.out.print("("+ arr[i] + " " + arr[j] + " " + arr[k]+ ")");
                    }
                    k++;
                }
                i--;
            }
                
    }
}

    public static void main(String[] args){
        int[] arr = {2,8,10,16,30,32,64};
        int n = arr.length;
        triplets(arr,n);
    }
    
}
