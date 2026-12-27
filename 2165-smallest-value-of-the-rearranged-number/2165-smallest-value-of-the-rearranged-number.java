class Solution {
    public long smallestNumber(long num){
        boolean negative = num<0;
        char[]arr = String.valueOf(Math.abs(num)).toCharArray();
        Arrays.sort(arr);
        if(negative){
            StringBuilder sb = new StringBuilder(new String(arr));
            return -Long.parseLong(sb.reverse().toString());
        }
        int i = 0;
        if(num==0)return 0;
        while(arr[i]=='0')i++;
        char temp = arr[0];
        arr[0] = arr[i];
        arr[i] = temp;
        return Long.parseLong(new String(arr));

   
    }
}