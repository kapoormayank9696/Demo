// Isomorphic Strings Algorithm Implementation In Java

import java.util.HashMap;
import java.util.Map;

public class IsomorphicStrings {

    // Is Isomorphic Function
    public static boolean isIsomorphic(String s, String t) {

        Map<Character, Character> m = new HashMap<>();

        for(int i = 0; i < s.length(); i++) {

            char ch1 = s.charAt(i);
            char ch2 = t.charAt(i);

            if(m.containsKey(ch1)) {
                if(m.get(ch1) != ch2) {
                    return false;
                }
            }
            else if(m.containsValue(ch2)) {
                return false;
            }
            else {
                m.put(ch1, ch2);
            }
        }

        return true;
    }

    // Main function
    public static void main(String[] args) {
        String s = "egg";
        String t = "add";

        System.out.println("String s is Isomorphic string : "+isIsomorphic(s, t));
    }
}
