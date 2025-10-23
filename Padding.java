public class Padding {
    public static void main(String[] args) {
       String str = "Hallo";
       System.out.println(padStart(str,10,'i'));
    }
    public static String padStart(String str, int length, char pad){
        StringBuilder sb = new StringBuilder(length);
        for(int i=0; i<length-str.length();i++){
            sb.append(pad);
        }
        sb.append(str);
        return sb.toString();
    }
    public static String padEnd(String str, int length, char pad){
        StringBuilder sb = new StringBuilder(length);
        sb.append(str);
        for(int i=str.length(); i<length;i++){
            sb.append(pad);
        }
        return sb.toString();
    }

}
