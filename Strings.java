// import java.util.*;

// public class Strings {
//     public static void ispalindrome(String str) {
// //         for (int i = 0; i < str.length(); i++) {
// //             System.out.print(str.charAt(i) + " ");
// //         }
// //         System.out.println();
// //     }

// //     public static void main(String args[]) {
// //         // Scanner sc = new Scanner(System.in);
// //         // String name = sc.next();
// //         // System.out.println(name);
// //         String firstname = "tony";
// //         String secondname = "stark";
// //         String fullname = firstname + " " + secondname;
// //         printletter(fullname);
// //     }
// // }
// for(int i =0;i<str.length()/2)
// import java.util.*;

// public class Strings {
//     public static boolean ispalindrome(String str) {
//         for (int i = 0; i < str.length() / 2; i++) {
//             int n = str.length();
//             if (str.charAt(i) != str.charAt(n - 1 - i)) {
//                 return false;
//             }
//         }
//         return true;
//     }

//     public static void main(String args[]) {
//         String str = "tony stark";
//         System.out.println(ispalindrome(str));
//     }
// }
import java.util.*;

public class Strings {
    public static float getshortestpath(String path) {
        int x = 0, y = 0;
        for (int i = 0; i < path.length(); i++) {

            char dir = path.charAt(i);
            if (dir == 'E') {
                x++;
            } else if (dir == 'W') {
                x--;
            } else if (dir == 'N') {
                y++;
            } else if (dir == 'S') {
                y--;
            }
        }
        int x2 = x * x;
        int y2 = y * y;
        return (float) Math.sqrt(x2 + y2);
    }

    public static void main(String args[]) {
        String path = "WNEENESENN";
        System.out.println(getshortestpath(path));
    }
}
