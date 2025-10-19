/**
 * Main.java
 * Menú para:
 *  1) Ingresar expresión
 *  2) Verificar paréntesis balanceados
 *  3) Convertir a postfija
 *  4) Evaluar expresión
 *  5) Interactuar manualmente con la pila de chars
 *  6) Salir
 */
import java.util.Scanner;

public class Main {
    private static String currentExpression = "";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pila manualStack = new Pila(); // pila para interacción manual
        boolean salir = false;

        while (!salir) {
            imprimirMenu();
            System.out.print("Seleccione opción: ");
            String opcion = sc.nextLine().trim();

            switch (opcion) {
                case "1":
                    System.out.print("Ingrese expresión aritmética (ej: (3+2)*-5  | soporta espacios y decimales): ");
                    currentExpression = sc.nextLine().trim();
                    System.out.println("Expresión almacenada: " + currentExpression);
                    break;

                case "2":
                    if (currentExpression.isEmpty()) {
                        System.out.println("No hay expresión almacenada. Ingrese una (opción 1).");
                        break;
                    }
                    boolean balanced = ExpressionUtils.areParenthesesBalanced(currentExpression);
                    System.out.println("Paréntesis balanceados? " + (balanced ? "Sí ✅" : "No ❌"));
                    break;

                case "3":
                    if (currentExpression.isEmpty()) {
                        System.out.println("No hay expresión almacenada. Ingrese una (opción 1).");
                        break;
                    }
                    if (!ExpressionUtils.areParenthesesBalanced(currentExpression)) {
                        System.out.println("Error: Los paréntesis no están balanceados. Corrija la expresión.");
                        break;
                    }
                    try {
                        String postfix = ExpressionUtils.infixToPostfix(currentExpression);
                        System.out.println("Postfija: " + postfix);
                    } catch (Exception e) {
                        System.out.println("Error en conversión: " + e.getMessage());
                    }
                    break;

                case "4":
                    if (currentExpression.isEmpty()) {
                        System.out.println("No hay expresión almacenada. Ingrese una (opción 1).");
                        break;
                    }
                    if (!ExpressionUtils.areParenthesesBalanced(currentExpression)) {
                        System.out.println("Error: Los paréntesis no están balanceados. Corrija la expresión.");
                        break;
                    }
                    try {
                        String postfix = ExpressionUtils.infixToPostfix(currentExpression);
                        double result = ExpressionUtils.evaluatePostfix(postfix);
                        System.out.println("Postfija: " + postfix);
                        System.out.println("Evaluación: " + result);
                    } catch (Exception e) {
                        System.out.println("Error al evaluar: " + e.getMessage());
                    }
                    break;

                case "5":
                    interactWithManualStack(sc, manualStack);
                    break;

                case "6":
                    System.out.println("Saliendo... ¡Éxitos con la entrega!");
                    salir = true;
                    break;

                default:
                    System.out.println("Opción inválida. Intente 1-6.");
            }
            System.out.println();
        }
        sc.close();
    }

    private static void imprimirMenu() {
        System.out.println("=== Pila: Análisis de expresiones aritméticas ===");
        System.out.println("1) Ingresar expresión");
        System.out.println("2) Verificar paréntesis balanceados");
        System.out.println("3) Convertir a notación postfija (infix -> postfix)");
        System.out.println("4) Evaluar expresión (si es numérica)");
        System.out.println("5) Interactuar manualmente con la Pila (push/pop/peek/mostrar)");
        System.out.println("6) Salir");
    }

    private static void interactWithManualStack(Scanner sc, Pila stack) {
        boolean back = false;
        while (!back) {
            System.out.println("--- Interacción Manual con Pila ---");
            System.out.println("a) Push (apilar carácter)");
            System.out.println("b) Pop (desapilar)");
            System.out.println("c) Peek (ver tope)");
            System.out.println("d) Mostrar pila");
            System.out.println("e) Vaciar pila");
            System.out.println("f) Volver al menú principal");
            System.out.print("Seleccione: ");
            String opt = sc.nextLine().trim().toLowerCase();

            switch (opt) {
                case "a":
                    System.out.print("Ingrese carácter a apilar (ej: '(' , '+', 'a', '5'): ");
                    String s = sc.nextLine();
                    if (s.isEmpty()) {
                        System.out.println("Entrada vacía.");
                    } else {
                        char c = s.charAt(0);
                        stack.push(c);
                        System.out.println("Apilado: " + c);
                    }
                    break;

                case "b":
                    try {
                        char popped = stack.pop();
                        System.out.println("Desapilado: " + popped);
                    } catch (IllegalStateException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case "c":
                    try {
                        char top = stack.peek();
                        System.out.println("Tope: " + top);
                    } catch (IllegalStateException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case "d":
                    System.out.println("Contenido (tope -> base): " + stack.mostrar());
                    break;

                case "e":
                    stack.clear();
                    System.out.println("Pila vaciada.");
                    break;

                case "f":
                    back = true;
                    break;

                default:
                    System.out.println("Opción inválida.");
            }
            System.out.println();
        }
    }
}

