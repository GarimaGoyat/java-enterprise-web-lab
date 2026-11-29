import java.util.*;

class LCM{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int x=a;
        int y=b;

        while(y!=0){
            int r=x%y;
            x=y;
            y=r;
        }

        int l=(a*b)/x;
        System.out.println(l);
    }
}