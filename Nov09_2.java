import java.util.Scanner;

public class Nov09_2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String s = scan.nextLine();

        int result = 0;
        if (s.length() % 2 == 0) {
            for (int i = 0; i < s.length(); i = i + 2) {
                int left = Nov09_2.romanToInt(s.charAt(i));
                int right = Nov09_2.romanToInt(s.charAt(i + 1));

                if (left >= right) {
                    result = result + (left + right);
                }
                else {
                    result = result + (right - left);
                }
            }
        }
        else {
            result = result + Nov09_2.romanToInt(s.charAt(0));

            for (int i = 1; i < s.length(); i = i + 2) {
                int left = Nov09_2.romanToInt(s.charAt(i));
                int right = Nov09_2.romanToInt(s.charAt(i + 1));

                if (left >= right) {
                    result = result + (left + right);
                }
                else {
                    result = result + (right - left);
                }
            }
        }
        System.out.println(result);
    }

    public static int romanToInt(char value) {
        switch (value) {
            case 'I':
                return 1;
            case 'V':
                return 5;
            case 'X':
                return 10;
            case 'L':
                return 50;
            case 'C':
                return 100;
            case 'D':
                return 500;
            case 'M':
                return 1000;
            default:
                return 0;
        }
    }
}