package leetcode.collections;

import java.util.Stack;

/**
 * User : Shein G.A.{@reeeray}
 * Date : 05.12.2026
 **/
public class ResultingStringAfterAdjacentRemovals_3561 {

    public static void main(String[] args) {

    }

    public static String resultingString(final String s) {
        final Stack<Character> stack = new Stack<Character>();
        stack.push(s.charAt(0));
        for(int i = 1; i < s.length(); i++) {
            if(stack.isEmpty()) {
                stack.push(s.charAt(i));
                continue;
            }
            final char prev = stack.peek();
            final int diff = Math.abs(prev - s.charAt(i));
            if(diff == 1 || diff == 25) {
                stack.pop();
            } else {
                stack.push(s.charAt(i));
            }
        }
        final StringBuilder res = new StringBuilder();
        for(final char c : stack) {
            res.append(c);
        }
        return res.toString();
    }

    public static String resultingStringMemoryOptimizedAlternative(final String s) {
        final StringBuilder res = new StringBuilder();
        for (final char c : s.toCharArray()) {
            if (res.length() > 0) {
                final int diff = Math.abs(res.charAt(res.length() - 1) - c);
                if (diff == 1 || diff == 25) {
                    res.deleteCharAt(res.length() - 1);
                    continue;
                }
            }
            res.append(c);
        }
        return res.toString();
    }
}
