package DSA_1;

// SEPERATE EVEN AND ODD INTO TWO ARRAYS

public class Arrays_18 {
    public static void main(String[] args){
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        int[] even = new int[arr.length];
        int[] odd = new int[arr.length];
        int x=0;
        int y=0;
        int evenCount = 0;
        int oddCount = 0;

        for (int i=0 ; i<arr.length ; i++){
            if (arr[i]%2 == 0){               
                even[x] = arr[i];
                x++; 
                evenCount++;               
            }else{                
                odd[y] = arr[i];
                y++;
                oddCount++;
            }
        }
        for(int i=0 ; i<evenCount ; i++){
            System.out.print(even[i] + " ");
        }
        System.out.println();
        for(int i=0 ; i<oddCount ; i++){
            System.out.print(odd[i] + " ");
        }
    }
}
