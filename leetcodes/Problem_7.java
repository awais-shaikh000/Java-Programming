package leetcodes;
import java.util.*;
public class Problem_7 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num;
        int lastDig;
        int rev = 0; 
        // int base = 0;
        System.err.println("Enter a number");
        num = sc.nextInt();

        if (num<0){
            // num = Math.abs(num);
        
            while (num<0){
                lastDig = num%10;
                if (rev > Integer.MIN_VALUE/10 || rev==Integer.MIN_VALUE/10 && lastDig<-8){
                    break;
                }
                rev = rev*10 + lastDig;
                num = num/10;
            }
            // rev = rev*(-1);
        System.out.println("Reversed number is :" + rev);
        }else{
            while (num>0){
                lastDig = num%10;
                if (rev < Integer.MAX_VALUE/10 || rev==Integer.MAX_VALUE/10 && lastDig>7){
                    break;
                }
                rev = rev*10 + lastDig;
                // base += 10 ;
                num = num/10;
            }
            
            System.out.println("Reversed number is :" + rev);
        }
        sc.close();
        
        
    }
    
}
