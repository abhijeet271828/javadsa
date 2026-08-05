public class pattern2 {
    public static void main(String []args){
        int n = 5;
        for(int i=1; i<=n; i++){//row
            for(int j=1; j<=i; j++){ //column
                System.out.print("*");
            }
            System.out.println();//shifts to next line and back to first loop
        }
    }
    
}
