class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for(int i=0;i<s.length();i++){
            char cur = s.charAt(i);
            if(cur=='[' || cur=='{'|| cur=='('){
                stack.push(cur);
            } // closing bracket case
            else{
                if(stack.isEmpty()){
                    return false;
                }
                char last = stack.pop();
                if(cur==']' && last !='['){
                    return false;
                }
                else if(cur=='}' && last !='{'){
                    return false;
                }
                else if(cur==')' && last !='('){
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}