import java.util.Stack;
import java.util.StringTokenizer;

public class ExampleBalancedParan {
    public boolean isBalancedExpr(String expr) {
        var storage = new Stack<String>();
        var tokenizer = new StringTokenizer(expr);
        String currentSymb;
        String stackSymb;
        var isValid = true;

        while (tokenizer.hasMoreTokens()) {
            currentSymb = tokenizer.nextToken();
            switch (currentSymb) {
                case "(":
                case "{":
                case "[":
                    storage.push(currentSymb);
                    break;

                case ")":
                    if (storage.empty()) {
                        isValid = false;
                        break;
                    } else {
                        stackSymb = storage.pop();
                        if (!(stackSymb.equals("("))) {
                            isValid = false;
                            break;
                        }
                    }
                    break;

                case "}":
                    if (storage.empty()) {
                        isValid = false;
                        break;
                    } else {
                        stackSymb = storage.pop();
                        if (!(stackSymb.equals("{"))) {
                            isValid = false;
                            break;
                        }
                    }
                    break;

                case "]":
                    if (storage.empty()) {
                        isValid = false;
                        break;
                    } else {
                        stackSymb = storage.pop();
                        if (!(stackSymb.equals("["))) {
                            isValid = false;
                            break;
                        }
                    }
                    break;
                default:
                    break;
            }
            if (isValid == false)
                return false;
        }

        if (!storage.isEmpty())
            return false;

        return isValid;
    }

    public void Help() {

    }
}
