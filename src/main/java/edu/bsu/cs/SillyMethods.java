package edu.bsu.cs;

public class SillyMethods {
    public boolean didGuess42(int num) {
        return num == 42;
    }

    public String countTo(int num) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i <= num; i++) {
            result.append(String.format("%d ", i));
        }
        result.deleteCharAt(result.length() - 1);
        return result.toString();
    }
}
