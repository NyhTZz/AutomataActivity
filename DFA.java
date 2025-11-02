import java.util.Scanner;

public class DFA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input: ");
        String input = sc.nextLine();
        String state = "q0";

        for (char ch : input.toCharArray()) {
            switch (state) {
                case "q0":
                    if (ch == '0') state = "q1";
                    else if (ch == '1') state = "q0";
                    break;

                case "q1":
                    if (ch == '0') state = "q1";
                    else if (ch == '1') state = "q2";
                    break;

                case "q2":
                    if (ch == '0') state = "q1";
                    else if (ch == '1') state = "q0";
                    break;

                default:
                    System.out.println("Invalid input character.");
                    return;
            }
        }

        if (state.equals("q2"))
            System.out.println("Output: Accepted");
        else
            System.out.println("Output: Rejected");

        sc.close();
    }
}