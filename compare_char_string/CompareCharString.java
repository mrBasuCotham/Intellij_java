package compare_char_string;

public class CompareCharString {
    public static void main(String[] args) {
        String firstname = "Suneil";
        if (firstname.charAt(0) == 'S') {
            System.out.println("begins with S");
        } else {
            System.out.println("does not begin with S");
        }

        if (firstname.substring(0,1).equals("S")){
            System.out.println("begins with S");
        } else {
            System.out.println("does not begin with S");
        }
    }
}
