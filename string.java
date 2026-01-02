public class string {
    public static int lengthOfLastWord(String s) {
        int count=0;
        int e=s.length()-1;
        while(s.charAt ( e )){
            count++;
            e--;
        }
        return count;
    }

    public static void main(String[] args) {
        String name = "A man, a plan, a canal: Panama";
        System.out.println(lengthOfLastWord (name));
    }
}