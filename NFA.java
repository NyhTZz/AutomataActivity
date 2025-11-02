import java.util.*;

public class NFA {
    private static Map<String, Map<Character, Set<String>>> nfa = new HashMap<>();
    private static Set<String> acceptingStates = new HashSet<>(Arrays.asList("q2"));

    static {
        nfa.put("q0", new HashMap<>());
        nfa.put("q1", new HashMap<>());
        nfa.put("q2", new HashMap<>());

        nfa.get("q0").put('a', new HashSet<>(Arrays.asList("q0", "q1")));
        nfa.get("q0").put('b', new HashSet<>(Arrays.asList("q0")));

        nfa.get("q1").put('a', new HashSet<>(Arrays.asList("q1")));
        nfa.get("q1").put('b', new HashSet<>(Arrays.asList("q2")));

        nfa.get("q2").put('a', new HashSet<>(Arrays.asList("q2")));
        nfa.get("q2").put('b', new HashSet<>(Arrays.asList("q2")));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input: ");
        String input = sc.nextLine();

        boolean accepted = simulateNFA("q0", input, 0);

        if (accepted)
            System.out.println("Output: Accepted");
        else
            System.out.println("Output: Rejected");

        sc.close();
    }

    private static boolean simulateNFA(String currentState, String input, int index) {
        if (index == input.length()) {
            return acceptingStates.contains(currentState);
        }

        char symbol = input.charAt(index);
        Set<String> nextStates = nfa.get(currentState).get(symbol);

        if (nextStates == null) return false;

        for (String next : nextStates) {
            if (simulateNFA(next, input, index + 1))
                return true;
        }

        return false;
    }
}