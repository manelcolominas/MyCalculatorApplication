package edu.upc.dsa.mycalculatorapplication;

import net.objecthunter.exp4j.ExpressionBuilder;
import net.objecthunter.exp4j.function.Function;

public class CalculatorResult {

    public static double evaluate(String expression, boolean isDegrees) {
        // Replace "sen" with "sin" to be compatible with exp4j
        expression = expression.replaceAll("sen", "sin");

        ExpressionBuilder builder = new ExpressionBuilder(expression);

        if (isDegrees) {
            Function sin = new Function("sin") {
                @Override
                public double apply(double... args) {
                    return Math.sin(Math.toRadians(args[0]));
                }
            };
            Function cos = new Function("cos") {
                @Override
                public double apply(double... args) {
                    return Math.cos(Math.toRadians(args[0]));
                }
            };
            builder.function(sin);
            builder.function(cos);
        }

        try {
            return builder.build().evaluate();
        } catch (Exception e) {
            // return NaN for invalid expressions
            return Double.NaN;
        }
    }
}
