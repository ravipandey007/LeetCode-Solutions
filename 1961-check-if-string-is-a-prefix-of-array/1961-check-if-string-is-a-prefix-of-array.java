class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String comp = "";
        for(int i = 0; i < words.length; i++){
            comp += words[i];

            if(comp.length() > s.length()){
                return false;
            }
            if(s.equals(comp)){
                return true;
            }
        }
        // if(comp.length() < s.length()){
        //     if(s.startsWith(comp)){
        //         return true;
        //     }
        // }
        return false;
    }
}