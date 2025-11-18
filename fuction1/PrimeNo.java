import java.util.Scanner;
class PrimeNo{
    public static boolean isPrime(int n){
        if(n<=1){
            int digit=n%10;
            
            return false;

        }
        for(int i=2;i<n/2;i++){
            if(n%i==0){
                return false;

            }
            
        }
        return true;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no");
        int n=sc.nextInt();

        if(isPrime(n)){
            System.out.println("Prime no");
        }
        else{
            System.out.println("Not Prime no");
        }
    }
}