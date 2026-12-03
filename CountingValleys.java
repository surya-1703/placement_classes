
import java.util.Scanner;

class CountingValleys {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of steps:");
        int n = sc.nextInt();

        System.out.println("Enter the path (U/D):");
        String path = sc.next();

        int level = 0;
        int valleys = 0;

        for(int i = 0; i < n; i++) {

            if(path.charAt(i) == 'U') {
                level++;
            }
            else if(path.charAt(i) == 'D') {
                level--;
            }

            if(level == 0 && path.charAt(i) == 'U') {
                valleys++;
            }
        }

        System.out.println("Number of valleys: " + valleys);

        sc.close();
    }
}
