import java.util.Arrays;

public class UnsignedHeader {

    public static int compareUnsignedHeaders(byte[] left, byte[] right) {

        return Arrays.compareUnsigned(left, right);
    }

    public static void main(String[] args) {

        byte[] a = {(byte) 200};
        byte[] b = {(byte) 50};
        byte[] c = {(byte) 127};

        int result1 = compareUnsignedHeaders(a, b);
        int result2 = compareUnsignedHeaders(a, c);

        System.out.println(result1 > 0);
        System.out.println(result2 > 0);

        if (!(result1 > 0 && result2 > 0)) {
            throw new AssertionError("Comparison failed");
        }

        System.out.println("All assertions passed");
    }
}