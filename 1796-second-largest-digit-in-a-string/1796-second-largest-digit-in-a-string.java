class Solution {
    public int secondHighest(String s) {
        int first = -1, second = -1;

        for(int i = 0; i < s.length(); i++) {
            int num = s.charAt(i) - '0';

            if(num >= 0 && num <= 9) {
                if(num > first) {
                    second = first;
                    first = num;
                } else if(num < first && num > second) {
                    second = num;
                }
            }
        }

        return second;
    }
}