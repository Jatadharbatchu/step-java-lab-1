import java.util.*;

public class TrimSpaces {
    public static int[] findTrimPoints(String s) {
        int start = 0, end = s.length() - 1;
        while (start < s.length() && s.charAt(start) == ' ') start++;
        while (end >= 0 && s.charAt(end) == ' ') end--;
        return new int[]{start, end};
    }

    public static String customSubstring(String s, int start, int end) {
        String res = "";
        for (int i = start; i <= end; i++) res += s.charAt(i);
        return res;
    }

    public static boolean customCompare(String s1, String s2) {
        if (s1.length() != s2.length()) return false;
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text with spaces: ");
        String input = sc.nextLine();
        int[] points = findTrimPoints(input);
        String trimmedCustom = customSubstring(input, points[0], points[1]);
        String trimmedBuiltIn = input.trim();
        System.out.println("Custom Trimmed: '" + trimmedCustom + "'");
        System.out.println("Built-in Trimmed: '" + trimmedBuiltIn + "'");
        System.out.println("Are both equal? " + customCompare(trimmedCustom, trimmedBuiltIn));
    }
}
