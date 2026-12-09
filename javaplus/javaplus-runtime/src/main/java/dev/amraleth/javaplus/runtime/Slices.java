package dev.amraleth.javaplus.runtime;

import java.util.*;

public final class Slices {

    private Slices() {
    }

    public static String slice(String s, int from) {
        return s.substring(from);
    }

    public static String slice(String s, int from, int to) {
        return s.substring(from, to);
    }

    public static <T> List<T> slice(List<T> list, int from) {
        return slice(list, from, list.size());
    }

    public static <T> List<T> slice(List<T> list, int from, int to) {
        return List.copyOf(list.subList(from, to));
    }

    public static <T> T[] slice(T[] array, int from) {
        return slice(array, from, array.length);
    }

    public static <T> T[] slice(T[] array, int from, int to) {
        Objects.checkFromToIndex(from, to, array.length);
        return Arrays.copyOfRange(array, from, to);
    }

    public static int[] slice(int[] array, int from) {
        return slice(array, from, array.length);
    }

    public static int[] slice(int[] array, int from, int to) {
        Objects.checkFromToIndex(from, to, array.length);
        return Arrays.copyOfRange(array, from, to);
    }

    public static long[] slice(long[] array, int from) {
        return slice(array, from, array.length);
    }

    public static long[] slice(long[] array, int from, int to) {
        Objects.checkFromToIndex(from, to, array.length);
        return Arrays.copyOfRange(array, from, to);
    }

    public static double[] slice(double[] array, int from) {
        return slice(array, from, array.length);
    }

    public static double[] slice(double[] array, int from, int to) {
        Objects.checkFromToIndex(from, to, array.length);
        return Arrays.copyOfRange(array, from, to);
    }

    public static float[] slice(float[] array, int from) {
        return slice(array, from, array.length);
    }

    public static float[] slice(float[] array, int from, int to) {
        Objects.checkFromToIndex(from, to, array.length);
        return Arrays.copyOfRange(array, from, to);
    }

    public static char[] slice(char[] array, int from) {
        return slice(array, from, array.length);
    }

    public static char[] slice(char[] array, int from, int to) {
        Objects.checkFromToIndex(from, to, array.length);
        return Arrays.copyOfRange(array, from, to);
    }

    public static byte[] slice(byte[] array, int from) {
        return slice(array, from, array.length);
    }

    public static byte[] slice(byte[] array, int from, int to) {
        Objects.checkFromToIndex(from, to, array.length);
        return Arrays.copyOfRange(array, from, to);
    }

    public static short[] slice(short[] array, int from) {
        return slice(array, from, array.length);
    }

    public static short[] slice(short[] array, int from, int to) {
        Objects.checkFromToIndex(from, to, array.length);
        return Arrays.copyOfRange(array, from, to);
    }

    public static boolean[] slice(boolean[] array, int from) {
        return slice(array, from, array.length);
    }

    public static boolean[] slice(boolean[] array, int from, int to) {
        Objects.checkFromToIndex(from, to, array.length);
        return Arrays.copyOfRange(array, from, to);
    }
}
