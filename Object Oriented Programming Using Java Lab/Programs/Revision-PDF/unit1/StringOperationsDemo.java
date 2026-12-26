package unit1;
public class StringOperationsDemo {
    public static void main(String[] args) {
        String word = "Java";
        System.out.println(word.length());
        System.out.println(word.toUpperCase());
        System.out.println(word.charAt(0));
        System.out.println(word.equals("JavAa"));
        System.out.println(word.substring(1, 3));  // Start included, end excluded.
        System.out.println(word.compareTo("Java"));
        System.out.println(word.concat(" Lab"));
        System.out.println(word);                  // concat did not change word.
    }
}
