import java.util.Scanner;
class charExample{
   public static boolean CheckAlphabet(char ch){
        if((ch>='a' && ch<='z'|| ch>='A' && ch<='Z')){
            return true;
        }
        else{
            return false;

        }
    }

    public static boolean CheckDigit(char ch){
        if(ch>='0' && ch<='9'){
            return true;

        }
        else{
            return false;
        }

    }

    

    public static boolean CheckSymbol(char ch){
        if(!(CheckAlphabet(ch) || CheckDigit(ch))){
            return true;
        }
        else{
            return false;
        }
    }
    
    // public Static boolean CheckCapital(int ch){
    //     if(ch>='A' && ch<='Z'){
    //         return true;
    //     }
    //     else{
    //         return false;
    //     }
        
   // }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Character:");
        char ch=sc.next().charAt(0);
        if(CheckSymbol(ch)){
            System.out.println("given no is Symbol");
        }
        else{
            System.out.println("not a Symbol");
        }
    }
}