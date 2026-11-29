import java.util.*;

class Digits{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int c=0;

        if(n==0)
            c=1;
        else{
            n=Math.abs(n);
            while(n>0){
                n=n/10;
                c++;
            }
        }

        System.out.println(c);
    }
}