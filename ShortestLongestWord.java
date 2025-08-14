import java.util.*;
public class ShortestLongestWord {
    public static String[] splitWords(String text) {
        List<String> words = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch != ' ') sb.append(ch);
            else if (sb.length() > 0) { words.add(sb.toString()); sb.setLength(0); }
        }
        if (sb.length() > 0) words.add(sb.toString());
        return words.toArray(new String[0]);
    }
    public static int getLength(String word) {
        int count = 0;
        for (char c : word.toCharArray()) count++;
        return count;
    }
    public static String[][] wordsWithLengths(String[] words) {
        String[][] arr = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            arr[i][0] = words[i];
            arr[i][1] = String.valueOf(getLength(words[i]));
        }
        return arr;
    }
    public static int[] findShortestLongest(String[][] arr) {
        int min = Integer.parseInt(arr[0][1]), max = min, minIndex = 0, maxIndex = 0;
        for (int i = 1; i < arr.length; i++) {
            int len = Integer.parseInt(arr[i][1]);
            if (len < min) { min = len; minIndex = i; }
            if (len > max) { max = len; maxIndex = i; }
        }
        return new int[]{minIndex, maxIndex};
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.nextLine();
        String[] words = splitWords(text);
        String[][] data = wordsWithLengths(words);
        int[] idx = findShortestLongest(data);
        System.out.println("Shortest: " + data[idx[0]][0]);
        System.out.println("Longest: " + data[idx[1]][0]);
    }
}
