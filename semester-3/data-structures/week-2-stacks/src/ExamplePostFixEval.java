import java.util.Scanner;
import java.util.Stack;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ExamplePostFixEval {
    private Scanner inputReader;
    private Stack<Integer> storage;
    private String expr;

    public ExamplePostFixEval(String expression) {
        inputReader = new Scanner(System.in);
        storage = new Stack<Integer>();
        expr = expression;
    }

    public void Solve() {
        var tokenizer = new StringTokenizer(expr);
        String currentSym;
        var numPattern = Pattern.compile("[0-9]+");
        Matcher matcher;

        while (tokenizer.hasMoreTokens()) {
            currentSym = tokenizer.nextToken();
            matcher = numPattern.matcher(currentSym);

            if (matcher.matches()) {
                storage.push(Integer.valueOf(currentSym));
            } else {
                var num2 = storage.pop();
                var num1 = storage.pop();

                switch (currentSym) {
                    case "+":

                        break;
                    case "-":

                        break;
                    case "*":

                        break;
                    case "/":

                        break;
                    default:
                        break;
                }
            }
        }
    }
}
