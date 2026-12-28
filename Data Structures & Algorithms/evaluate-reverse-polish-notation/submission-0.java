class Solution {
    public int evalRPN(String[] tokens) {
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        for (String token : tokens){
            if(token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")){
                int op2 = stack.pop();
                int op1 = stack.pop();

                switch(token){
                    case "+" -> stack.push(op1 + op2);
                    case "-" -> stack.push(op1 - op2);
                    case "*" -> stack.push(op1 * op2);
                    case "/" -> stack.push(op1 / op2);
                }
            }else{
                stack.push(Integer.parseInt(token));
            }
        }
        return stack.pop();
    }
}
