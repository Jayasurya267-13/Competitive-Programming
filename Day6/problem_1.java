import java.util.*;

class Main{
    public static void main(String[] args){
        @SuppressWarnings("resource")
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        int cnt=0;
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        for(char ch: s.toCharArray()){
            if(map.get(ch)==1){
                System.out.print(ch);
                cnt++;
                break;
            }
        }
        if(cnt==0){
            System.out.print(-1);
        }
        
    }
}