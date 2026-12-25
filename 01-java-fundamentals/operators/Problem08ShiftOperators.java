public class Problem08ShiftOperators {
    public static void main(String[] args) {
        int a = 8;  // 32-bit binary: 00000000 00000000 00000000 00001000
        int b = -8; // 32-bit binary: 11111111 11111111 11111111 11111000 (Two's complement)

        System.out.println(a << 1);  // 16 - Shifts bits left by 1 (fills right with 0): 0000...00010000 (8 * 2^1)
        System.out.println(a << 2);  // 32 - Shifts bits left by 2 (fills right with 00): 0000...00100000 (8 * 2^2)
        System.out.println(a >> 1);  // 4 - Shifts bits right by 1, keeping sign bit '0' on left: 0000...00000100 (8 / 2^1)
        System.out.println(b >> 1);  // -4 - Shifts bits right by 1, preserving negative sign bit '1' on left: 1111...11111100 (-8 / 2^1)
        System.out.println(b >>> 1); // 2147483644 - Shifts bits right by 1, forcing '0' on left (flips sign to positive): 01111111 11111111 11111111 11111100

    }
}
