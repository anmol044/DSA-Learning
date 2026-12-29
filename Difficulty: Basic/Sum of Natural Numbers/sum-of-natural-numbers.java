import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int ans = sum(n);
        System.out.print(ans);
        // code here
            }
        public static int sum(int n){
            int total = 0;
            for(int i=1; i<=n; i++){
                total += i;
        }
        return total;
    }
}