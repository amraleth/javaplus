public class Sanity {
    public static void main(String[] args) {
        String test = "Hello World";
        System.out.println(test[0]);       // H

        System.out.println(test[0..<2]);   // He
        System.out.println(test[0..2]);    // Hel
    }
}
