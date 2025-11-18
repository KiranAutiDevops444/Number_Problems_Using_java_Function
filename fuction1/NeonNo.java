import java.util.Scanner;
class NeonNo{
    public static boolean isNeon(int n){
        int sum=0;
        int sq=n*n;
        while(sq>0){
            sum+=sq%10;
            sq/=10;
        }
        return sum==n;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the no:");
        int n=sc.nextInt();

        if(isNeon(n)){
            System.out.println("Neon no");

        }
        else{
            System.out.println("not a Neon no");
        }
    }
}