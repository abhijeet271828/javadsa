public class pattern9 {
    public static void main(String []args){
        int n = 5;
        for(int i=1; i<=n; i++){//row
            for(int j=1; j<=n-i; j++){ //column
                System.out.print(" ");
            }
            for(int j=1; j<=2*i-1; j++){ //column
                System.out.print("*");
            }
            System.out.println();//shifts to next line and back to first loop
        }
        for(int k=n; k >=1; k--){//row
            for(int j=1; j<=n-k; j++){ //column
                System.out.print(" ");
            }
            for(int j=1; j<=2*k-1; j++){ //column
                System.out.print("*");
            }
            System.out.println();//shifts to next line and back to first loop
        }
    }
    
}

