import java.util.Arrays;

public class ex6 {

    public static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }

    public static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {

        Object[][] a = {
            {"Java", 10, 20.5},
            {"Python", 20, new Object[]{"A", "B"}}
        };

        Object[][] b = {
            {"Java", 10, 20.5},
            {"Python", 20, new Object[]{"A", "B"}}
        };

        System.out.println(areSheetsEqual(a, b));

        System.out.println(sheetDigest(a));
        System.out.println(sheetDigest(b));
    }
}