import java.util.Arrays;

public class Encode {
    public static void main(String[] args) {

        String str = "Hallo";
        byte[] bytes = str.getBytes();

        for(int i = 0; i< bytes.length;i++){
            bytes[i]-='A';
        }

        System.out.println(Arrays.toString(bytes));
    }

}
