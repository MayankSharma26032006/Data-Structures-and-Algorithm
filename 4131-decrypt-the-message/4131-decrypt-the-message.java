class Solution {
    public String decryptMessage(String s) {
        StringBuilder ans = new StringBuilder();
        int i = 0;
        int n = s.length();
        while(i<n){
            int start = i;
            while(i<n&&s.charAt(i)!='#')i++;
            String word = s.substring(start,i);
            i++;
            int shift = 0;
            while(i<n&&Character.isDigit(s.charAt(i))){
                shift = (shift*10+(s.charAt(i)-'0'))%26;
                i++;
            }
            for(int j = 0;j<word.length();j++){
                char c = (char)('a'+(word.charAt(j)-'a'-shift+26)%26);
                ans.append(c);
            }
            if(i<n&&s.charAt(i)==' '){
                ans.append(' ');
                i++;
            }
        }
        return ans.toString();
    }
}