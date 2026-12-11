// import java.util.*;

// public class comapreANDsubstring {
//     public static String substring(String str, int Si, int Ei) {
//         String strg = "";
//         for (int i = Si; i < Ei; i++) {
//             strg += str.charAt(i);
//         }
//         return strg;
//     }

//     public static void main(String args[]) {
//         String str = "helloworld";
//         System.out.println(substring(str, 0, 5));
//         String s1 = "tony";
//         String s2 = "tony";
//         String s3 = new String("tony");
//         if (s1 == s2) {
//             System.out.println("both are same ");
//         } else {
//             System.out.println("Strings are not same");
//         }
//         if (s1 == s3) {
//             System.out.println("both are same ");
//         } else {
//             System.out.println("Strings are not same");
//         }
//         if (s1.equals(s3)) {
//             System.out.println("both are same ");
//         } else {
//             System.out.println("Strings are not same");
//         }
//     }
// }
// import java.util.*;

// public class compareANDsubstring {
//     public static void main(String args[]) {
//         String fruits[] = { "apple", "mango", "banana", "watermelon" };
//         String largest = fruits[0];
//         for (int i = 1; i < fruits.length; i++) {
//             if (largest.compareTo(fruits[i]) < 0) {
//                 largest = fruits[i];
//             }
//         }
//         System.out.println("the largest string is " + largest);
//     }
// }
// import java.util.*;

// public class compareANDsubstring {
//     public static void main(String args[]) {
// StringBuilder sb = new StringBuilder("");
// for (char ch = 'a'; ch <= 'z'; ch++) {
// sb.append(ch);
// }
// System.out.println(sb.length());
// }
// }
// String str = "hello";
// str = str + "world";
// System.out.println(str);
// }
// }
// StringBuilder sb = new StringBuilder("hello");
// sb.append("world");
// String str = sb.toString();
// System.out.println(str);
// }
// ]
// ]
//         String str = "TONY STARK";
//         for (int i = 0; i < str.length(); i++) {
//             char ch = str.charAt(i);
//             System.out.print(Character.toUpperCase(ch));
//         }
//     }
// }
import java.util.*;

public class compareANDsubstring {
    public static String compress(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            Integer count = 1;
            while (i < str.length() - 1 && str.charAt(i) == str.charAt(i + 1)) {
                count++;
                i++;
            }
            sb.append(str.charAt(i));
            if (count > 1) {
                sb.append(count);
            }
        }
        return sb.toString();
    }

    public static void main(String args[]) {
        String str = "aaabbbcccdde";
        System.out.println(compress(str));
    }
}