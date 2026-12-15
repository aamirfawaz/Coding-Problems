/* 
Given an integer n. You need to recreate the pattern given below for any value of N. Let's say for N = 5, the pattern should look like as below:
*****
*****
*****
*****
*****
Print the pattern in the function given to you.
*/

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();

        for(int i=0;i<N;i++){
            for(int j=0;j<N;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
