public class StringMethodsDemo {
    public static void main(String[] args) {

        // 1. charAt() Example
        String str1 = "ABC";
        char ch = str1.charAt(1);
        System.out.println("Character at index 1: " + ch);

        // 2. getChars() Example
        String s = "Welcome to Java programming ";
        int start = 10;
        int end = 14;
        char buf[] = new char[end - start];

        s.getChars(start, end, buf, 0);
        System.out.print("getChars output: ");
        System.out.println(buf);

        // 3. getBytes() Example
        String str2 = "abcd";
        byte[] bytes = str2.getBytes();
        System.out.print("Byte values: ");
        for (byte b : bytes) {
            System.out.print(b + " ");
        }
        System.out.println();

        // 4. toCharArray() Example
        String s1 = "Advance Java ";
        char[] chArray = s1.toCharArray();

        System.out.print("toCharArray output: ");
        for (int i = 0; i < chArray.length; i++) {
            System.out.print(chArray[i] + " ");
        }
    }
}