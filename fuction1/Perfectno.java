class Perfectno{
    public static boolean isPerfect(int n){
        int sum=0;
        for(int i=1;i<n;i++){
            if(n%i==0){
                sum+=i;
            }

        }
        return sum==n;
    }
    public static void main(String[] args){
        int arr[]={6,12,28,15,496};
        for(int n=0;n<arr.length;n++){
            if(isPerfect(arr[n])){
                System.out.println(n+" index no is Perfect");
            }
        }

    }
}