
    import java.util.*;
class State {
        int id;
        Map<Character, List<State>> transitions = new HashMap<>();

        State(int id) {
            this.id = id;
        }

        void addTransition(char symbol, State state) {
            transitions.computeIfAbsent(symbol, k -> new ArrayList<>()).add(state);
        }
    }

    class NFA {
        State start;
        State end;

        NFA(State start, State end) {
            this.start = start;
            this.end = end;
        }
    }

    public class RegexToNFA {
        private int stateCount = 0;

        public NFA regexToNFA(String regex) {
            Stack<NFA> stack = new Stack<>();
            for (char c : regex.toCharArray()) {
                if (c == '*') {
                    NFA nfa = stack.pop();
                    State start = new State(stateCount++);
                    State end = new State(stateCount++);
                    start.addTransition('\0', nfa.start);
                    start.addTransition('\0', end);
                    nfa.end.addTransition('\0', nfa.start);
                    nfa.end.addTransition('\0', end);
                    stack.push(new NFA(start, end));
                } else {
                    State start = new State(stateCount++);
                    State end = new State(stateCount++);
                    start.addTransition(c, end);
                    stack.push(new NFA(start, end));
                }
            }
            return stack.pop();
        }

        public static void main(String[] args) {
            RegexToNFA converter = new RegexToNFA();
            NFA nfa = converter.regexToNFA("a*b");
            System.out.println("NFA created with start state: " + nfa.start.id + " and end state: " + nfa.end.id);
        }
    }


