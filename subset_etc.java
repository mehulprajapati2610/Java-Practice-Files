

import java.util.*;
public class subset_etc {
    public static void main(String[] args) {
        System.out.println(diceRet("",4));
    }

    static void subSeq(String p,String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        char c= up.charAt(0);

        subSeq(p+c,up.substring(1));
        subSeq(p,up.substring(1));
    }
    static ArrayList<String> subSeqRet(String p,String up){
        if(up.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        char c= up.charAt(0);

        ArrayList<String> left = subSeqRet(p+c,up.substring(1));
        ArrayList<String> right = subSeqRet(p,up.substring(1));

        left.addAll(right);
        return left;
    }
    static String skip1(String up){
        if(up.isEmpty()){
            return "";
        }
        char c= up.charAt(0);

        if(c=='a'){
            return skip1(up.substring(1));
        }else{
            return c + skip1(up.substring(1));
        }
    }
    static String skipApple(String up){
        if(up.isEmpty()){
            return "";
        }
        if(up.startsWith("apple")){
            return skipApple(up.substring(5));
        }else{
            return up.charAt(0) + skipApple(up.substring(1));
        }
    }

    static void permutations(String p,String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        char c= up.charAt(0);

        for(int i=0;i<=p.length();i++){
            String f = p.substring(0,i);
            String s = p.substring(i,p.length());
            permutations(f + c + s,up.substring(1) );
        }
    }
    static void dice(String p , int target){
        if(target==0){
            System.out.println(p);
            return;
        }

        for(int i=1 ; i<=6 && i<=target ; i++){
            dice(p+i,target - i);
        }
    }
    static ArrayList<String> diceRet(String p , int target){
        if(target==0){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> list = new ArrayList<>();
        for(int i=1 ; i<=6 && i<=target ; i++){
            list.addAll(diceRet(p+i,target - i));
        }
        return list;
    }
}
