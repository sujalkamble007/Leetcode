class Solution {
public:
    string resultingString(string s) {
        string st;
        for(int i=0;i<s.size();i++){
            if(!st.empty()){
                char top=st.back();
                int diff= abs(s[i]-top);

                if(diff==1 || diff==25){
                    st.pop_back();
                    continue;
                }
            }
            st.push_back(s[i]);
        }
        return st;
    }
};