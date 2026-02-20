public class RPNCalculator {
    public double evaluate(String expression,boolean trace) {

        Stack<Double> stack = new LinkedStack<>();

        String[] tokens = expression.split(" ");
        for (String token : tokens) {

            if (isNumber(token)) {
                stack.push(Double.parseDouble(token));
            }
            else {

                double b = stack.pop();
                double a = stack.pop();
                if (token.equals("+")) {
                    stack.push(a + b);
                }
                else if (token.equals("-")) {
                    stack.push(a - b);
                }
                else if (token.equals("*")) {
                    stack.push(a * b);
                }
                else if (token.equals("/")) {
                    stack.push(a / b);
                }
                else if (token.equals("^")) {
                    stack.push(Math.pow(a, b));
                }
                else {
                    throw new RuntimeException("Invalid operator: " + token);
                }

            }
            if (trace) {
                System.out.println("Token: " + token + " | Stack size: " + stack.size());
            }

        }
        if (stack.size() != 1) {
            throw new RuntimeException("Invalid RPN expression.");
        }

        return stack.pop();


    }
    private boolean isNumber(String str) {
        try {
            Double.parseDouble(str);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}


