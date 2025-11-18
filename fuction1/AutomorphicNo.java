import java.util.Scanner;
class AutomorphicNo{
    public static boolean isAM(int n){
       int squ=n*n;
       int temp=n;
       while(temp>0){
        if(temp%10 != squ%10){
            return false;
        }
        temp=temp/10;
        squ=squ/10;

       }
       return true;
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the no:");
        int n=sc.nextInt();
        if(isAM(n)){
            System.out.println("given no is Automorphic");
        }
        else{
            System.out.println("given no is not Automorphic");
        }

    }
}