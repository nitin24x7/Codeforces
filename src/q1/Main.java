package q1;
import java.util.*;
public class Main{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        int n = sc.nextInt();
        int w = sc.nextInt();
        int ans=(k*w*(w+1))/2;
        ans=ans-n;
        if(ans<=0) System.out.println(0);
        System.out.println(ans);
    }
}
