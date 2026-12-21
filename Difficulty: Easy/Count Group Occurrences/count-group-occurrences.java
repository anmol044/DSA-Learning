import java.util.*;
class Solution {
    int getCount(String s, int k) {
        
        HashMap<Character, Integer> map = new HashMap<>();
        int count = 0;
        map.put(s.charAt(0),1);
         for(int i=1; i<s.length(); i++){
             if(s.charAt(i) != s.charAt(i-1)){
                map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0)+1);
             }
         }
        
        for(int key : map.values()){
            if(key == k){
                count++;
            }
        }
        return count;
    }
}