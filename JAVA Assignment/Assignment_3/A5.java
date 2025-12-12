public class A5 {
    public static void main(String[] args) {
        int n = 2; // Number of terms in the series
        int sum = 0;
        int term = 0;            //0/
        for (int i = 1; i <= n; i++) {
            term = term * 10 + i;//1/11
            sum += term;         //1/12
        }
        System.out.println(sum);
    }
}