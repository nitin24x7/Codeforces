package q8;
import java.util.Scanner;
import java.lang.Math;

public class Main{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i=0;i<t;i++){
            int n = sc.nextInt();
            int odd=0;
            int type1=0; //can be either 0 or 2
            int type2=0; // can be either 0 or 2
            for(int j=0;j<n;j++){
                int a=sc.nextInt();
                if((a&1)==1){
                    odd++;
                }
                else if(((a/2)&1)==0){
                    type1++;
                }
                else{
                    type2++;
                }
            }
            System.out.println(Math.max(odd,Math.max(type1,type2)));
        }
    }
}