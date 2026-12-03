
import java.util.Scanner;

class SockMerchant {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of socks:");
        int n = sc.nextInt();
        int ar[] = new int[n];
        System.out.println("Enter sock colors:");
        for(int i = 0; i < n; i++) {
            ar[i] = sc.nextInt();
        }

        int count = 0;
        for(int i = 0; i < n; i++) {
            if(ar[i] != -1) {
                for(int j = i + 1; j < n; j++) {
                    if(ar[i] == ar[j]) {
                        System.out.println("Pair found: " + ar[i]);
                        count++;
                        ar[j] = -1;
                        break;
                    }
                }
                ar[i] = -1;
            }
        }
        System.out.println("Total number of pairs: " + count);
        sc.close();
    }
}
