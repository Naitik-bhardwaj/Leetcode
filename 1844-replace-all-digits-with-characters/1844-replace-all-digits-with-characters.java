class Solution {
    public String replaceDigits(String s) {
        StringBuilder st = new StringBuilder();
        for(int j=0;j<s.length();j+=2){
            st.append(s.charAt(j));
            if(j+1 < s.length()){
                char ch = (char)(s.charAt(j) + s.charAt(j+1)-'0');
                st.append(ch);
            }
        }
        return st.toString();
    }
}