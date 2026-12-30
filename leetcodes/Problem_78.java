package leetcodes;

// SUBSETS

import java.util.*;
public class Problem_78 {
    public static void main(String[] args) {
        int arr[] = {1,2,3};
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> ans = new ArrayList<>();

        Subset(arr, 0, ans, list);
        System.out.println(list);
    }

    public static void Subset(int[] arr, int idx, List<Integer> ans, List<List<Integer>> list){
        if(idx == arr.length){
            List<Integer> temp = new ArrayList<>(ans);

            // for(int i=0 ; i<ans.size() ; i++){
            //     temp.add(ans.get(i));
            // }
            list.add(temp);
            return;
        }

        int elem = arr[idx];
        ans.add(elem);
        Subset(arr, idx+1, ans, list);

        ans.remove(ans.size()-1);

        Subset(arr, idx+1, ans, list);
    }
    
}
