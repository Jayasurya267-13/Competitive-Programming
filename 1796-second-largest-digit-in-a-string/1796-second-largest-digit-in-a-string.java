class Solution {
    public int secondHighest(String s) {
        int n=s.length();
        int fir=-1,sec=-1;
        for(char c: s.toCharArray()){
            if(c>='0'&& c<='9'){
                int dig=c-'0';
                if(dig>fir){
                    sec=fir;
                    fir=dig;
                }
                else if(dig<fir && dig > sec){
                    sec=dig;
                }
            }
            
        }
        return sec;

    }
}