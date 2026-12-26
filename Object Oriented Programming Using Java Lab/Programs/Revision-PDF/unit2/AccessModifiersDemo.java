package unit2;
public class AccessModifiersDemo {
    static class Example {
        public String publicText = "public";
        protected String protectedText = "protected";
        String packageText = "package-private";
        private final String privateText = "private";
        String getPrivateText() {
            return privateText;
        }
    }
    public static void main(String[] args) {
        Example example = new Example();
        System.out.println(example.publicText);
        System.out.println(example.protectedText);
        System.out.println(example.packageText);
        System.out.println(example.getPrivateText());
    }
}
