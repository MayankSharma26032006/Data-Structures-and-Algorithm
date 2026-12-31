class Solution {
    public int maxVowels(String s, int k) {
        int ans = 0;
        int count = 0;
        for(int i = 0;i<k;i++){
            if(isVowel(s.charAt(i))){
                count++;
            }
        }
        ans = count;
        for(int j = k;j<s.length();j++){
            if(isVowel(s.charAt(j))){
                count++;
            }
            if(isVowel(s.charAt(j-k))){
                count--;
            }
            ans = Math.max(ans,count);
        }
        return ans;
    }
    public boolean isVowel(Character s){
        if(s=='a'||s=='e'||s=='i'||s=='o'||s=='u'){
            return true;
        }
        else{
            return false;
        }
    }
}