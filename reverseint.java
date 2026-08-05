public class reverseint {
     public static void main(String []args){
    int n = 1234;
    int rev = 0;

    while(n != 0) {
        int digit = n%10; // gives last digit of the number//4//3//2//1
        rev = rev*10 + digit; // adds last digit to the reverse number//4(0*10+4)//43(4*10+3)//432(43*10+2)//4321(432*10+1)
        n = n/10; // removes last digit from the number//123//12//1//0
        }
        System.out.println("Reverse of the number is: " + rev);
    }

}