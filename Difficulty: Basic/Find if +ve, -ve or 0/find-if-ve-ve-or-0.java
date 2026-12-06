import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // code here
        if(n>0){
            System.out.print("Positive");
        }
        if(n<0){
            System.out.print("Negative");
        }
        if(n==0){
            System.out.print("Zero");
        }
    }
}