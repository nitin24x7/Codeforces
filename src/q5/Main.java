package q5;
import java.util.Scanner;
public class Main{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int t=sc.nextInt();
        for(int i=0;i<t;i++){
            int n=sc.nextInt();
            for(int j=1;j<=n;j++){
                System.out.println(j);
            }
        }
    }
}