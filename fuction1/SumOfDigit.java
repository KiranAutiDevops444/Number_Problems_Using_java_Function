import java.util.Scanner;
class SumOfDigit{
    public static int sumfun(int num){
        int sum=0;
        while(num!=0){
            int digit=num%10;       //get last Digit
            sum+=digit;             //Add to sum
            num/=10;                //Remove last Digit
        }
        
        return sum;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a no:");
        int number=sc.nextInt();


        int result=sumfun(number);
        System.out.println(result);
    }
}