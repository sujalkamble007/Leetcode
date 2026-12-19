class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder str = new StringBuilder();
        for(String c : words){
            str.append(c);
            if(s.equals(str.toString())) return true;
        }
        System.out.println(str.toString());
        return false;
    }
}