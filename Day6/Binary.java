package Day6PracticeProblems;

public class Binary {

    static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    public static void main(String[] args) {

        int n = Integer.parseInt(args[0]);
        String binary = Util.toBinary(n);

        System.out.println("Binary (32-bit): " + binary);

        String last8Bits = binary.substring(24);
        String swapped =
                last8Bits.substring(4) + last8Bits.substring(0, 4);

        int swappedDecimal = Integer.parseInt(swapped, 2);

        System.out.println("After swapping nibbles: " + swappedDecimal);

        if (isPowerOfTwo(swappedDecimal))
            System.out.println("Power of 2: YES");
        else
            System.out.println("Power of 2: NO");
    }
}