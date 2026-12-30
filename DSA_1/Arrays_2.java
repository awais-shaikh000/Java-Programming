package DSA_1;

public class Arrays_2 {

    public static void main(String[] args){
        int[] arr = new int[6];
        arr[0] = 12;
        arr[1] = 24;
        arr[2] = 36;
        arr[3] = 48;
        arr[4] = 60;
        arr[5] = 72;

        System.out.println(arr[0]);
        System.out.println(arr[1]);
        System.out.println(arr[2]);
        System.out.println(arr[3]);
        System.out.println(arr[4]);
        System.out.println(arr[5]);

        System.out.println("Array length : " + (arr.length));

        System.out.println("First element : " + arr[0]);

        System.out.println("Last Element : " + arr[(arr.length-1)]);

        String[] names = new String[4];
        System.out.println(names[0]);
        System.out.println(names[1]);
        System.out.println(names[2]);
        System.out.println(names[3]);

    }
    
}
