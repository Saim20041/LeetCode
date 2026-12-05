class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        Deque<Integer> stack = new ArrayDeque<>();
        for(int i = 0; i < s.length(); i++){
            int ch = s.charAt(i) - 'a';
            if(stack.isEmpty()){
                stack.push(ch);
            }
            else if(Math.abs(stack.peek()-ch)==1){
                stack.pop();
            }
            else if((stack.peek() == 0 && ch == 25) || (stack.peek() == 25 && ch == 0)){
                stack.pop();
            }
            else{
                stack.push(ch);
            }
        }
        while(!stack.isEmpty()){
            char ch = (char) ((int) stack.pop() + 'a');
            
            sb.append(ch);
        }
        sb.reverse();
        return sb.toString();
    }
}