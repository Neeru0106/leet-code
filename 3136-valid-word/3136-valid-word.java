class Solution {
    public boolean isValid(String word) {
        int n=word.length();
        if(n<3){
            return false;
        }
        word=word.toLowerCase();
        boolean v=false;
        boolean c=false;
        for(char c1:word.toCharArray()){
            if(c1<='z' && c1>='a'){
                if(c1=='a' || c1=='e' || c1=='i' || c1=='o' || c1=='u'){
                    v=true;
                } else{
                    c=true;
                }
            } else if(c1>='0' && c1<='9'){
                continue;
            } else{
                return false;
            }
        }
        if(v && c){
            return true;
        }
        return false;
    }
}