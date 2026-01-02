public class Pattern {
    public static void main(String[] args) {
        int rows = 4;
        for(int i=0;i<rows;i++){
            for(int j=0;j<=i;j++){
                System.out.print(j+1);
            }
            for(int k=0;k<2 * (rows - i - 1);k++){
                System.out.print(" ");
            }
            for(int j=i;j>=0;j--){
                System.out.print(j+1);
            }
            System.out.println ();
        }
    }
}