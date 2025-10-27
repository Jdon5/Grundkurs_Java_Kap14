public class Palindrom {
    private String text;

    public Palindrom(String text){
        this.text = text.toUpperCase().replaceAll("[^a-zA-Z0-9]", "");
    }
    public String getText(){
        return text;
    }

    public boolean isPalindrom(){

        int j = text.length()-1;
        for(int i=0; i<text.length();i++){
            if(text.charAt(i) != text.charAt(j--))
                 return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Palindrom test = new Palindrom("Jesse");

        System.out.println(test.isPalindrom());
    }

}
