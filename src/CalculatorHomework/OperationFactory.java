package CalculatorHomework;

public class OperationFactory {
    public static Operation getOperation(String operator) {
        switch (operator) {
            case "+":
                return new Addition();
            case "-":
                return new Subtraction();
            case "*":
                return new Multiplication();
            case "/":
                return new Division();
            default:
                throw new IllegalArgumentException("不支援的運算符號: " + operator);
        }
    }
}
