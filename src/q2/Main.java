package q2;
import java.util.Scanner;
public class Main{
    public static void main (String [] args){
        Scanner sc = new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int count=0;
        int r=b/a;
        if(b%a!=0){
            System.out.println(-1);
            return ;
        }
        while(r%2==0){
            r/=2;
            count++;
        }
        while(r%3==0){
            r/=3;
            count++;
        }
        if(r==1) System.out.println(count);
        else System.out.println(-1);

    }
}