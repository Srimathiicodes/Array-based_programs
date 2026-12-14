import java.util.Arrays;

public class NestedGrid {

    public static boolean areSheetsEqual(Object[][] a, Object[][] b) {

        return Arrays.deepEquals(a, b);
    }

    public static int sheetDigest(Object[][] grid) {

        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {

        Object[][] sheet1 = {
            {"Maths", 90, 95.5},
            {"Science", 85, new Object[]{10, 20}}
        };

        Object[][] sheet2 = {
            {"Maths", 90, 95.5},
            {"Science", 85, new Object[]{10, 20}}
        };

        System.out.println(areSheetsEqual(sheet1, sheet2));

        System.out.println(sheetDigest(sheet1));
        System.out.println(sheetDigest(sheet2));
    }
}