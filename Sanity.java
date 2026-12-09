public class Sanity {

    private static final char[] ITEMS = {'a', 'b', 'c', 'd'};
    private static int cursor = 0;

    static Character peek() {
        return cursor < ITEMS.length ? ITEMS[cursor] : null;
    }

    static void advance() {
        cursor++;
    }

    public static void main(String[] args) {
        String test = "Hello World";
        System.out.println(test[0]);       // H

        System.out.println(test[0..<2]);   // He
        System.out.println(test[0..2]);    // Hel
        System.out.println(test[1..]);     // ello World
        System.out.println(test[..2]);     // Hel
        System.out.println(test[..<2]);    // He

        while (Character val = peek(); val != null) {
            System.out.println(val);
            advance();
        }
    }
}
