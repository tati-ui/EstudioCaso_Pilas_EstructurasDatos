/**
 * ExpressionUtils.java
 * Utilidades para:
 *  - validar paréntesis balanceados
 *  - convertir infijo -> postfijo (números multi-dígito, + - * / ^ y paréntesis)
 *  - evaluar expresión postfija usando PilaDouble (no java.util.Stack)
 */
public class ExpressionUtils {

    // Precedencia de operadores
    private static int precedence(char op) {
        switch (op) {
            case '^': return 4;
            case '*':
            case '/': return 3;
            case '+':
            case '-': return 2;
            default: return 0;
        }
    }

    // Asociatividad: ^ es asociativo a la derecha
    private static boolean isRightAssociative(char op) {
        return op == '^';
    }

    private static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
    }

    /**
     * Verifica si los paréntesis (), {}, [] están balanceados.
     */
    public static boolean areParenthesesBalanced(String expr) {
        Pila stack = new Pila();
        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else if (c == ')' || c == '}' || c == ']') {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if (!matches(top, c)) return false;
            }
        }
        return stack.isEmpty();
    }

    private static boolean matches(char open, char close) {
        return (open == '(' && close == ')') ||
                (open == '{' && close == '}') ||
                (open == '[' && close == ']');
    }

    /**
     * Convierte una expresión infija a postfija.
     * Devuelve tokens separados por espacios (permite multi-dígito y decimales).
     */
    public static String infixToPostfix(String infix) {
        StringBuilder output = new StringBuilder();
        Pila opStack = new Pila();

        int i = 0;
        while (i < infix.length()) {
            char c = infix.charAt(i);

            // Ignorar espacios
            if (Character.isWhitespace(c)) {
                i++;
                continue;
            }

            // Detectar número (multi-dígito/decimal)
            if (Character.isDigit(c) || c == '.') {
                StringBuilder number = new StringBuilder();
                while (i < infix.length() && (Character.isDigit(infix.charAt(i)) || infix.charAt(i) == '.')) {
                    number.append(infix.charAt(i));
                    i++;
                }
                output.append(number).append(' ');
                continue; // ya avanzamos i
            }

            // Manejar signo unario negativo: -N si está al inicio o tras '(' u operador
            if (c == '-' && (i == 0 || isOperatorOrLeftParen(infix, i - 1))) {
                StringBuilder number = new StringBuilder("-");
                i++;
                // Debe venir un número
                if (i >= infix.length() || !(Character.isDigit(infix.charAt(i)) || infix.charAt(i) == '.')) {
                    throw new IllegalArgumentException("Signo '-' unario no seguido de número en posición " + (i - 1));
                }
                while (i < infix.length() && (Character.isDigit(infix.charAt(i)) || infix.charAt(i) == '.')) {
                    number.append(infix.charAt(i));
                    i++;
                }
                output.append(number).append(' ');
                continue;
            }

            if (c == '(') {
                opStack.push(c);
            } else if (c == ')') {
                // Pop hasta '('
                while (!opStack.isEmpty() && opStack.peek() != '(') {
                    output.append(opStack.pop()).append(' ');
                }
                if (!opStack.isEmpty() && opStack.peek() == '(') {
                    opStack.pop(); // remover '('
                } else {
                    throw new IllegalArgumentException("Paréntesis desbalanceados en la expresión.");
                }
            } else if (isOperator(c)) {
                // manejar precedencia y asociatividad
                while (!opStack.isEmpty() && isOperator(opStack.peek())) {
                    char topOp = opStack.peek();
                    int pTop = precedence(topOp);
                    int pCurr = precedence(c);
                    boolean right = isRightAssociative(c);

                    if ((right && pCurr < pTop) || (!right && pCurr <= pTop)) {
                        output.append(opStack.pop()).append(' ');
                    } else {
                        break;
                    }
                }
                opStack.push(c);
            } else {
                // Carácter no válido (si querés aceptar variables, podrías permitir letras aquí)
                throw new IllegalArgumentException("Carácter inválido en la expresión: '" + c + "'");
            }
            i++;
        }

        // Vaciar la pila de operadores
        while (!opStack.isEmpty()) {
            char op = opStack.pop();
            if (op == '(' || op == ')') {
                throw new IllegalArgumentException("Paréntesis desbalanceados en la expresión.");
            }
            output.append(op).append(' ');
        }

        return output.toString().trim();
    }

    private static boolean isOperatorOrLeftParen(String s, int idx) {
        char prev = s.charAt(idx);
        return isOperator(prev) || prev == '(';
    }

    /**
     * Evalúa una expresión en notación postfija (tokens separados por espacios).
     * Usa PilaDouble (que es tu propia estructura).
     */
    public static double evaluatePostfix(String postfix) {
        PilaDouble eval = new PilaDouble();
        String[] tokens = postfix.split("\\s+");

        for (String tok : tokens) {
            if (tok.isEmpty()) continue;

            if (isNumeric(tok)) {
                eval.push(Double.parseDouble(tok));
            } else if (tok.length() == 1 && isOperator(tok.charAt(0))) {
                if (eval.size() < 2) {
                    throw new IllegalArgumentException("Expresión postfija inválida: operandos insuficientes.");
                }
                double b = eval.pop();
                double a = eval.pop();
                double res = applyOperator(a, b, tok.charAt(0));
                eval.push(res);
            } else {
                throw new IllegalArgumentException("Token inválido en postfija: " + tok);
            }
        }

        if (eval.size() != 1) {
            throw new IllegalArgumentException("Expresión postfija inválida al finalizar la evaluación.");
        }
        return eval.pop();
    }

    private static boolean isNumeric(String s) {
        try {
            Double.parseDouble(s);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private static double applyOperator(double a, double b, char op) {
        switch (op) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/':
                if (b == 0) throw new ArithmeticException("División por cero.");
                return a / b;
            case '^': return Math.pow(a, b);
            default: throw new IllegalArgumentException("Operador desconocido: " + op);
        }
    }
}
