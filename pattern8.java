public class pattern8 {
    public static void main(String []args){
        int n = 5;
        for(int i=n; i >=1; i--){//row
            for(int j=1; j<=n-i; j++){ //column
                System.out.print(" ");
            }
            for(int j=1; j<=2*i-1; j++){ //column
                System.out.print("*");
            }
            System.out.println();//shifts to next line and back to first loop
        }
    }
    
}
