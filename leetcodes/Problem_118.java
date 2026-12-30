package leetcodes;

import java.util.ArrayList;
import java.util.List;
public class Problem_118 {
    public static void main(String[] args){
        List<List<Integer>> ans = new   ArrayList<>();
        int n=5;
        for(int i=0 ; i<n ; i++){
            ans.add(new ArrayList<>());
            for(int j=0 ; j<=i ; j++){
                
                if(j==0 || i==j ){
                    ans.get(i).add(1);
                }else{
                    ans.get(i).add(ans.get(i-1).get(j) + ans.get(i-1).get(j-1));
                }
            }
        }
        for(int i=0 ; i<ans.size() ; i++){
            for(int j=0 ; j<ans.get(i).size() ; j++){
                System.out.print(ans.get(i).get(j) + " ");
            }
            System.out.println();
        }
    }
}
