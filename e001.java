import java.util.Scanner;

class PowerSeries {
    PowerSeries() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x: ");
        int x = sc.nextInt();

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print(Math.pow(x, i) + " ");
        }
    }

    public static void main(String[] args) {
        PowerSeries obj = new PowerSeries();
    }
}