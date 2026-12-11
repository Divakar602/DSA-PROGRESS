import java.util.*;

public class Main {
    public static void main(String[] args) {
        String str= "Divakar";
        str = str.replace('i','y');
        str = str.toUpperCase();
        for (int i=0 ; i<str.length ();i++){
      System.out.println(str.charAt(i));
        }
    }
}
