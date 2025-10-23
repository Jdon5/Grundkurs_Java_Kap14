public class DelimitedString {
    public static void main(String[] args) {
        String str = "Hallo";
        System.out.println(delimitedString(str, 'H','l'));
    }

    public static String delimitedString(String s, char start, char end){
        return s.substring(s.indexOf(start),s.lastIndexOf(end)+1);
    }
}
