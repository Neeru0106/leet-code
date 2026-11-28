class Solution {
    public boolean areOccurrencesEqual(String s) {
        int n=s.length();
        int[] freq=new int[26];
        for(char c:s.toCharArray()){
            freq[c-'a']++;
        }
        int verify=0;
        for(int i=0;i<26;i++){
            if(freq[i]!=0 && verify==0){
                verify=freq[i];
            }
            if(verify!=0 && freq[i]!=0 && freq[i]!=verify){
                return false;
            }
        }
        return true;
    }
}