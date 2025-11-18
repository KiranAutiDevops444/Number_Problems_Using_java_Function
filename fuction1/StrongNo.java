import java.util.Scanner;
class StrongNo{
    public static int factorial(int n){
        int fact=1;
        for(int i=1;i<=n;i++){
            fact*=i;
        }
        return fact;
    }

    public static boolean isStrong(int n){
        int temp=n;
        int sum=0;
        while(temp>0){
            int d=temp%10;
            sum+=factorial(d);
            temp/=10;
        }
        return sum==n;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a no:");
        int n=sc.nextInt();

        if(isStrong(n)){
            System.out.println("Strong no");
        }
        else{
            System.out.println("Not a Strong no");
        }
        
    }

}