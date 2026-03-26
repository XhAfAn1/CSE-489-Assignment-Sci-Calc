package com.example.calcui;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.material.button.MaterialButton;

public class MainActivity extends Activity {

    private TextView tvEquation;
    private TextView tvResult;
    private StringBuilder equation = new StringBuilder();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.sci_ui);

        tvEquation = findViewById(R.id.tvEquation);
        tvResult = findViewById(R.id.tvResult);

        tvEquation.setText("0");
        tvResult.setText("0");

        setupButtons(findViewById(android.R.id.content));
    }

    private void setupButtons(View view) {
        if (view instanceof MaterialButton) {
            MaterialButton button = (MaterialButton) view;
            button.setOnClickListener(v -> onButtonClick(button.getText().toString()));
        } else if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++) {
                setupButtons(group.getChildAt(i));
            }
        }
    }

    private void onButtonClick(String text) {
        if (text == null || text.trim().isEmpty()) return;

        switch (text) {
            case "AC":
                equation.setLength(0);
                tvEquation.setText("0");
                tvResult.setText("0");
                return;
            case "⌫":
                if (equation.length() > 0) {
                    equation.deleteCharAt(equation.length() - 1);
                    tvEquation.setText(equation.toString());
                }
                return;
            case "EXE":
            case "=":
                calculateResult();
                return;
            case "■/□":
                equation.append("/");
                break;
            case "√■":
                equation.append("√(");
                break;
            case "■²":
                equation.append("^2");
                break;
            case "■^■":
                equation.append("^");
                break;
            case "log_■(■)":
                equation.append("log(");
                break;
            case "sin":
            case "cos":
            case "tan":
            case "log":
            case "ln":
                equation.append(text).append("(");
                break;
            case "×10ˣ":
                equation.append("*10^");
                break;
            case "ON":
            case "HOME":
            case "SETTINGS":
            case "⚙":
            case "⌂":
            case "↩":
            case "∧":
            case "v":
            case "<":
            case ">":
            case "OK":
            case "SHIFT":
            case "VARIABLE":
            case "FUNCTION":
            case "CATALOG":
            case "TOOLS":
            case "FORMAT":
            case "...":
            case "[C]":
            case "f(x)":
            case "Ans":
            case "return":
                // Ignore navigation/command buttons for formula
                return;
            default:
                // Digits, basic operators (+, -, x, /)
                equation.append(text);
                break;
        }
        tvEquation.setText(equation.toString());
    }

    private void calculateResult() {
        if (equation.length() == 0) return;
        try {
            // Replace display symbols with math operators
            String expr = equation.toString()
                    .replace("×", "*")
                    .replace("÷", "/");
            double res = eval(expr);
            
            // Format to remove trailing .0 if integer
            if(res == (long) res) {
                tvResult.setText(String.format("%d", (long)res));
            } else {
                tvResult.setText(String.format("%s", res));
            }
        } catch (Exception e) {
            tvResult.setText("Error");
        }
    }

    public static double eval(final String str) {
        return new Object() {
            int pos = -1, ch;

            void nextChar() {
                ch = (++pos < str.length()) ? str.charAt(pos) : -1;
            }

            boolean eat(int charToEat) {
                while (ch == ' ') nextChar();
                if (ch == charToEat) {
                    nextChar();
                    return true;
                }
                return false;
            }

            double parse() {
                nextChar();
                double x = parseExpression();
                if (pos < str.length()) throw new RuntimeException("Unexpected: " + (char)ch);
                return x;
            }

            double parseExpression() {
                double x = parseTerm();
                for (;;) {
                    if      (eat('+')) x += parseTerm(); // addition
                    else if (eat('-')) x -= parseTerm(); // subtraction
                    else return x;
                }
            }

            double parseTerm() {
                double x = parseFactor();
                for (;;) {
                    if      (eat('*')) x *= parseFactor(); // multiplication
                    else if (eat('/')) x /= parseFactor(); // division
                    else return x;
                }
            }

            double parseFactor() {
                if (eat('+')) return parseFactor(); // unary plus
                if (eat('-')) return -parseFactor(); // unary minus

                double x;
                int startPos = this.pos;
                if (eat('(')) { // parentheses
                    x = parseExpression();
                    eat(')');
                } else if ((ch >= '0' && ch <= '9') || ch == '.') { // numbers
                    while ((ch >= '0' && ch <= '9') || ch == '.') nextChar();
                    x = Double.parseDouble(str.substring(startPos, this.pos));
                } else if ((ch >= 'a' && ch <= 'z') || ch == '√') { // functions
                    while ((ch >= 'a' && ch <= 'z') || ch == '√') nextChar();
                    String func = str.substring(startPos, this.pos);
                    x = parseFactor();
                    if (func.equals("sqrt") || func.equals("√")) x = Math.sqrt(x);
                    else if (func.equals("sin")) x = Math.sin(Math.toRadians(x));
                    else if (func.equals("cos")) x = Math.cos(Math.toRadians(x));
                    else if (func.equals("tan")) x = Math.tan(Math.toRadians(x));
                    else if (func.equals("log")) x = Math.log10(x);
                    else if (func.equals("ln")) x = Math.log(x);
                    else throw new RuntimeException("Unknown function: " + func);
                } else {
                    throw new RuntimeException("Unexpected: " + (char)ch);
                }

                if (eat('^')) x = Math.pow(x, parseFactor()); // exponentiation

                return x;
            }
        }.parse();
    }
}