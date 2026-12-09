package dev.amraleth.javaplus.sample;

import java.util.Arrays;
import java.util.List;

public final class Main {

    private static final String[] ITEMS = {"a", "b", "c"};
    private static int cursor = 0;

    public static void main(String... args) {
        String test = "HELLO WORLD";
        System.out.println(test[0]);
        System.out.println(test[0..1]);
        System.out.println(test[6..]);

        int[] nums = {1, 2, 3, 4};
        System.out.println(Arrays.toString(nums[1..2]));
        System.out.println(List.of("x", "y", "z")[..<2]);

        while (String val = peek(); val != null){
            System.out.println(val);
            advance();
        }
    }

    static String peek() {
        return cursor < ITEMS.length ? ITEMS[cursor] : null;
    }

    static void advance() {
        cursor++;
    }
}