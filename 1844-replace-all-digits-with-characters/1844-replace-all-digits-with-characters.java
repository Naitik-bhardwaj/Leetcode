class Solution {
    public String replaceDigits(String s) {
        StringBuilder st = new StringBuilder();
        for(int j=0;j<s.length();j+=2){
            int i = j;
            while(i<j+2 && i<s.length()){
                char ch;
                if(i == j) st.append(s.charAt(i));
                else st.append((char)(s.charAt(i) + s.charAt(i-1)-'0'));
                i++;
            }
        }
        return st.toString();
    }
}