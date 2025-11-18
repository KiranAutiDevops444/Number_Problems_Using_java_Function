import java.util.*;
class SpyNo{
    public static boolean isSpy(int n){
        int sum=0;
        int prod=1;
        while(n>0){
            int d=n%10;
            sum+=d;
            prod*=d;
            n/=10;
        }
        return sum==prod;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a no:");
        int n=sc.nextInt();
        if(isSpy(n)){
            System.out.println("Spy no");
        }
        else{
            System.out.println("not a Spy no");
        }
       // System.out.println(isSpy(n)?"Spy no":"Not Spy");
    }
}