package CompanySpecific.CapitalOne.q1;

import java.util.HashMap;
import java.util.Stack;

public class ValidParentheses {
    public boolean isValid(String s) {
        HashMap<Character, Character> map = new HashMap<>();
        map.put('}', '{');
        map.put(')', '(');
        map.put(']', '[');

        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            if (map.containsKey(s.charAt(i))) {
                if(stack.empty() || !stack.peek().equals(map.get(s.charAt(i)))){
                    return false;
                }else {
                    stack.pop();
                }
            } else {
                stack.add(s.charAt(i));
            }
        }
        return stack.empty();
    }
}
