class Solution {
    public List<String> findAndReplacePattern(String[] words, String pattern){
        List<String> ans = new ArrayList<>();
        for(int i = 0;i<words.length;i++){
            if(check(words[i], pattern))ans.add(words[i]);
        }
        return ans;     
    }
    public boolean check(String words, String pattern){
        HashMap<Character,Character> map1 = new HashMap<>();
        HashMap<Character,Character> map2 = new HashMap<>();
        for(int i = 0;i<words.length();i++){
            char w = words.charAt(i);
            char p = pattern.charAt(i);
            if(map1.containsKey(p)){
                if(map1.get(p)!=w)return false;
            }
            else{
                map1.put(p,w);
            }
            if(map2.containsKey(w)){
                if(map2.get(w)!=p)return false;
            }
            else{
                map2.put(w,p);
            }
            
        }
        return true;
    }
}