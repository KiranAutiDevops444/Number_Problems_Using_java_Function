import java.util.Scanner;
class ArmstrongNo{
    

    public static int cube(int n){
        return n*n*n;

    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the no:");
        int n=sc.nextInt();

        int sum=0;
        int temp=n;
        while(n>0){
            int rem=n%10;
            sum=sum+cube(rem);
            n=n/10;
        }
        if(sum==temp){
            System.out.println("Armstrong no");
        }
        else{
            System.out.println("Not a Armstrong no");
        }
    }
}

