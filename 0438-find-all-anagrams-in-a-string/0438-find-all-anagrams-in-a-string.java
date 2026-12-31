class Solution {
    public List<Integer> findAnagrams(String s, String p){
        List<Integer> ans = new ArrayList<>();
        HashMap<Character,Integer>map = new HashMap<>();
        for(int i = 0;i<p.length();i++){
            Character ch = p.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        HashMap<Character,Integer>window = new HashMap<>();
        if(s.length() < p.length()){
            return ans;
        }
        for(int i = 0;i<p.length();i++){
            Character ch = s.charAt(i);
            window.put(ch,window.getOrDefault(ch,0)+1);
            
        }
        int k = p.length();
        if(map.equals(window)){
            ans.add(0);
        }
        for(int i = k;i<s.length();i++){
            char old = s.charAt(i-k);
            window.put(old,window.get(old)-1);
            if(window.get(old)==0){
                window.remove(old);
            }
            char ch = s.charAt(i);
            window.put(ch,window.getOrDefault(ch,0)+1);
            if(map.equals(window)){
                ans.add(i-k+1);
            }
        }
        return ans;
    }
}