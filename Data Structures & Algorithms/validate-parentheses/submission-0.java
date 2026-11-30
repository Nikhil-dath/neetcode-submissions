

class Solution {
    public boolean isValid(String s) {

        List<Character> open = new ArrayList<>(Arrays.asList('{', '[', '('));
        List<Character> closed = new ArrayList<>(Arrays.asList('}', ']', ')'));

        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (open.contains(ch)) {
                stack.push(ch);
            }
            else if (closed.contains(ch)) {

                if (stack.isEmpty()) {
                    return false;
                }

                char popped = stack.pop();

                if (ch == '}' && popped != '{') {
                    return false;
                }
                else if (ch == ']' && popped != '[') {
                    return false;
                }
                else if (ch == ')' && popped != '(') {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }
}
