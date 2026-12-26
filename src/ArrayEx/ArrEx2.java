package ArrayEx;

public class ArrEx2 {
    public static void main(String[] args) {
        int[] a = {15, 25, 35, 45, 30};
        int sum = 0;
        float avg = 0;
        for (int i = 0; i < a.length; i++) {
            sum += a[i];
            avg = sum / 5;
        }
        System.out.println("Total Sum = " + sum);
        System.out.println("Average = " + avg);
    }
}
