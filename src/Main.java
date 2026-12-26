//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[] a = {42, 17, 89, 5, 63, 28};
        int largest=a[0];
        int smallest=a[0];
        for (int i = 0; i < a.length; i++) {
            if (a[i] > largest) {
                largest=a[i];
            } if(a[i]<smallest){
                smallest=a[i];
            }
        }
        System.out.println("Largest No. = " + largest);
        System.out.println("Smallest No. = " + smallest);

        }
    }
