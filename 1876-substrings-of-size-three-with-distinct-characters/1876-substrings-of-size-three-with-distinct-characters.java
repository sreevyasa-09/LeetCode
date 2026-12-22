class Solution {
    public int countGoodSubstrings(String s) {
     int k = 3;
     int i = 0;
     int res = 0;

     Set<Character> window = new HashSet<>();

     for(int j = 0; j < s.length(); j++){
        while(window.contains(s.charAt(j))){
            window.remove(s.charAt(i));
            i++;
        }
        window.add(s.charAt(j));
        if(window.size() == k){
                res++;
                window.remove(s.charAt(i));
                i++;
            }
     }  
     return res;
    }
}