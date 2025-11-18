import java.util.Scanner;
class ReverseNo{
    public static int isReverse(int n){
        int rev=0;
        while(n!=0){
            int digit=n%10;
            rev=rev*10+digit;
            n/=10;
        }
        return rev;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter a no:");
        int n=sc.nextInt();
        
        int reversed=isReverse(n);
            System.out.println("Reverse no:"+reversed);
       
    }
}