package com.example.calcui;
import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.button.MaterialButton;
import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;
import net.objecthunter.exp4j.operator.Operator;
import org.apache.commons.math3.fraction.Fraction;
import org.apache.commons.math3.util.CombinatoricsUtils;
import java.util.ArrayList;
import net.objecthunter.exp4j.function.Function;

public class MainActivity extends Activity {

    TextView tvEquation;
    TextView tvResult;
    TextView tvModeIndicator;
    TextView tvAngleModeIndicator;
    boolean isRadian = false;
    StringBuilder equation = new StringBuilder();
    boolean isShiftOn = false;
    static ArrayList<String> historyEquations = new ArrayList<>();
    static ArrayList<String> historyResults = new ArrayList<>();
    int historyIndex = -1;

    MaterialButton btnOn,btnSettingsIcon, btnHome, btnReturn, btnUp, btnLeft, btnOk,
            btnRight, btnDown, btnUp2, btnDown2, btnShift, btnVarX, btnFunction,
            btnCatalog, btnTools, btnX2, btnFraction, btnSqrt, btnSquare, btnPower, btnLogBase,
            btnAns, btnSin, btnCos, btnTan, btnOpenParen, btnCloseParen,btn7, btn8, btn9,
            btnDel, btnAc,btn4, btn5, btn6, btnMultiply, btnDivide,btn1, btn2, btn3,
            btnPlus, btnMinus,btn0, btnDot, btnExp, btnFormat, btnExe;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.sci_ui);

        tvEquation = findViewById(R.id.tvEquation);
        tvResult = findViewById(R.id.tvResult);
        tvModeIndicator = findViewById(R.id.tvModeIndicator);
        tvAngleModeIndicator = findViewById(R.id.tvAngleModeIndicator);

        tvEquation.setText("0");
        tvResult.setText("0");
        tvModeIndicator.setText("Decimal");
        tvAngleModeIndicator.setText("Degree");




        btnOn = findViewById(R.id.btn_on);
        btnSettingsIcon = findViewById(R.id.btn_setting);
        btnHome = findViewById(R.id.btn_home);
        btnReturn = findViewById(R.id.btn_return);
        
        btnUp = findViewById(R.id.btn_up);
        btnLeft = findViewById(R.id.btn_left);
        btnOk = findViewById(R.id.btn_ok);
        btnRight = findViewById(R.id.btn_right);
        btnDown = findViewById(R.id.btn_down);
        btnUp2 = findViewById(R.id.btn_up2);
        btnDown2 = findViewById(R.id.btn_down2); 
              
        btnShift = findViewById(R.id.btn_shift);
        btnVarX = findViewById(R.id.btn_var_x);
        btnFunction = findViewById(R.id.btn_fx);
        btnCatalog = findViewById(R.id.btn_catalog);
        btnTools = findViewById(R.id.btn_tools);
        btnX2 = findViewById(R.id.btn_x_2);
        
        btnFraction = findViewById(R.id.btn_fraction);
        btnSqrt = findViewById(R.id.btn_sqrt);
        btnSquare = findViewById(R.id.btn_square);
        btnPower = findViewById(R.id.btn_power);
        btnLogBase = findViewById(R.id.btn_log_base);
        
        btnAns = findViewById(R.id.btn_ans);
        btnSin = findViewById(R.id.btn_sin);
        btnCos = findViewById(R.id.btn_cos);
        btnTan = findViewById(R.id.btn_tan);
        btnOpenParen = findViewById(R.id.btn_open_paren);
        btnCloseParen = findViewById(R.id.btn_close_paren);
        
        btn7 = findViewById(R.id.btn_7);
        btn8 = findViewById(R.id.btn_8);
        btn9 = findViewById(R.id.btn_9);
        btnDel = findViewById(R.id.btn_del);
        btnAc = findViewById(R.id.btn_ac);
        
        btn4 = findViewById(R.id.btn_4);
        btn5 = findViewById(R.id.btn_5);
        btn6 = findViewById(R.id.btn_6);
        btnMultiply = findViewById(R.id.btn_multiply);
        btnDivide = findViewById(R.id.btn_divide);
        
        btn1 = findViewById(R.id.btn_1);
        btn2 = findViewById(R.id.btn_2);
        btn3 = findViewById(R.id.btn_3);
        btnPlus = findViewById(R.id.btn_plus);
        btnMinus = findViewById(R.id.btn_minus);
        
        btn0 = findViewById(R.id.btn_0);
        btnDot = findViewById(R.id.btn_dot);
        btnExp = findViewById(R.id.btn_exp);
        btnFormat = findViewById(R.id.btn_format);
        btnExe = findViewById(R.id.btn_exe);

        startlistening();
    }


    private void startlistening() {
        //numbers
        btn0.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                equation.append("0");
                tvEquation.setText(equation.toString());
            }
        });

        btn1.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                equation.append("1");
                tvEquation.setText(equation.toString());
            }
        });

        btn2.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                equation.append("2");
                tvEquation.setText(equation.toString());
            }
        });

        btn3.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                equation.append("3");
                tvEquation.setText(equation.toString());
            }
        });

        btn4.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                equation.append("4");
                tvEquation.setText(equation.toString());
            }
        });

        btn5.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                equation.append("5");
                tvEquation.setText(equation.toString());
            }
        });

        btn6.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                equation.append("6");
                tvEquation.setText(equation.toString());
            }
        });

        btn7.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                equation.append("7");
                tvEquation.setText(equation.toString());
            }
        });

        btn8.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                equation.append("8");
                tvEquation.setText(equation.toString());
            }
        });

        btn9.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                equation.append("9");
                tvEquation.setText(equation.toString());
            }
        });

        //operations
        btnDot.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                equation.append(".");
                tvEquation.setText(equation.toString());
            }
        });

        btnPlus.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                equation.append("+");
                tvEquation.setText(equation.toString());
            }
        });

        btnMinus.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                equation.append("-");
                tvEquation.setText(equation.toString());
            }
        });

        btnMultiply.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                equation.append("×");
                tvEquation.setText(equation.toString());
            }
        });

        btnDivide.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                equation.append("÷");
                tvEquation.setText(equation.toString());
            }
        });

        btnOpenParen.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                equation.append("(");
                tvEquation.setText(equation.toString());
            }
        });

        btnCloseParen.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                equation.append(")");
                tvEquation.setText(equation.toString());
            }
        });

        btnFraction.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                equation.append("/");
                tvEquation.setText(equation.toString());
            }
        });

        btnPower.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                equation.append("^");
                tvEquation.setText(equation.toString());
            }
        });

        btnLogBase.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                equation.append("log(");
                tvEquation.setText(equation.toString());
            }
        });

        btnAns.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                equation.append("Ans");
                tvEquation.setText(equation.toString());
            }
        });

        btnExp.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                equation.append("*10^");
                tvEquation.setText(equation.toString());
            }
        });

        //shift buttons
        btnSqrt.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                if (isShiftOn) {
                    equation.append("x√");
                } else {
                    equation.append("√(");
                }
                tvEquation.setText(equation.toString());
            }
        });

        btnSquare.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                if (isShiftOn) {
                    equation.append("^3");
                } else {
                    equation.append("^2");
                }
                tvEquation.setText(equation.toString());
            }
        });

        btnSin.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                if (isShiftOn) {
                    equation.append("sin⁻¹(");
                } else {
                    equation.append("sin(");
                }
                tvEquation.setText(equation.toString());
            }
        });

        btnCos.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                if (isShiftOn) {
                    equation.append("cos⁻¹(");
                } else {
                    equation.append("cos(");
                }
                tvEquation.setText(equation.toString());
            }
        });

        btnTan.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                if (isShiftOn) {
                    equation.append("tan⁻¹(");
                } else {
                    equation.append("tan(");
                }
                tvEquation.setText(equation.toString());
            }
        });

        btnVarX.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                if (isShiftOn) {
                    equation.append("ln(");
                } else {
                    equation.append("e");
                }
                tvEquation.setText(equation.toString());
            }
        });

        //other functions
        btnX2.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                equation.append(btnX2.getText().toString());
                tvEquation.setText(equation.toString());
            }
        });

        btnFunction.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                equation.append(btnFunction.getText().toString());
                tvEquation.setText(equation.toString());
            }
        });

        btnCatalog.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                equation.append(btnCatalog.getText().toString());
                tvEquation.setText(equation.toString());
            }
        });

        //actions
        btnAc.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                historyIndex = historyEquations.size();
                equation = new StringBuilder();
                tvEquation.setText("0");
                tvResult.setText("0");
                tvModeIndicator.setText("Decimal");
                tvAngleModeIndicator.setText(isRadian ? "Radian" : "Degree");
            }
        });

        btnDel.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                if (equation.length() > 0) {
                    equation.deleteCharAt(equation.length() - 1);
                }
                if (equation.length() == 0) {
                    tvEquation.setText("0");
                    tvResult.setText("0");
                } else {
                    tvEquation.setText(equation.toString());
                }
            }
        });

        btnExe.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                calculateResult();
            }
        });

        btnFormat.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                if (!tvResult.getText().toString().isEmpty()) {
                    formatResult(tvResult.getText().toString());
                }
            }
        });

        btnOn.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                if (tvResult.getText().toString().isEmpty()) {
                    equation.setLength(0);
                    tvEquation.setText("0");
                    tvResult.setText("0");
                    tvModeIndicator.setText("Decimal");
                    tvAngleModeIndicator.setText(isRadian ? "Radian" : "Degree");
                } else {
                    equation.setLength(0);
                    tvEquation.setText("");
                    tvEquation.setHint("");
                    tvResult.setText("");
                    tvModeIndicator.setText("");
                    tvAngleModeIndicator.setText("");
                }
            }
        });

        //shift other buttons
        btnSettingsIcon.setOnClickListener(v -> {
            isRadian = !isRadian;
            tvAngleModeIndicator.setText(isRadian ? "Radian" : "Degree");
        });

        btnShift.setOnClickListener(v -> {
            isShiftOn = !isShiftOn;
            btnVarX.setText(isShiftOn ? "ln" : "e");
            btnSqrt.setText(isShiftOn ? "■√■" : "√■");
            btnSquare.setText(isShiftOn ? "■³" : "■²");
            btnSin.setText(isShiftOn ? "sin⁻¹" : "sin");
            btnCos.setText(isShiftOn ? "cos⁻¹" : "cos");
            btnTan.setText(isShiftOn ? "tan⁻¹" : "tan");
        });

        btnUp2.setOnClickListener(v -> {
            if (historyIndex > 0) {
                historyIndex--;
                equation = new StringBuilder(historyEquations.get(historyIndex));
                tvEquation.setText(equation.toString());
                tvResult.setText(historyResults.get(historyIndex));
                if (historyResults.get(historyIndex).contains("/")) {
                    tvModeIndicator.setText("Fraction");
                } else {
                    tvModeIndicator.setText("Decimal");
                }
            }
        });

        btnDown2.setOnClickListener(v -> {
            if (historyIndex < historyEquations.size() - 1) {
                historyIndex++;
                equation = new StringBuilder(historyEquations.get(historyIndex));
                tvEquation.setText(equation.toString());
                tvResult.setText(historyResults.get(historyIndex));
                if (historyResults.get(historyIndex).contains("/")) {
                    tvModeIndicator.setText("Fraction");
                } else {
                    tvModeIndicator.setText("Decimal");
                }
            } else {
                historyIndex = historyEquations.size();
                equation = new StringBuilder();
                tvEquation.setText("0");
                tvResult.setText("0");
                tvModeIndicator.setText("Decimal");
            }
        });
    }
    void formatResult(String result) {

        if (result.contains("/")) {
            String[] p = result.split("/");
            double dec = Double.parseDouble(p[0]) / Double.parseDouble(p[1]);
            if (dec == (long) dec) tvResult.setText(String.valueOf((long) dec));
            else tvResult.setText(String.valueOf(dec));
            tvModeIndicator.setText("Decimal");
        } else {
            double dec = Double.parseDouble(result);
            if (dec == (long) dec) return;
            Fraction fraction = new Fraction(dec, 1.0E-6, 100);
            tvResult.setText(fraction.getNumerator() + "/" + fraction.getDenominator());
            tvModeIndicator.setText("Fraction");
        }
    }

    private void calculateResult() {
        if (equation.length() == 0) return;
        
        try {
            SharedPreferences prefs = getSharedPreferences("CalculatorPrefs", MODE_PRIVATE);
            double ansValue = 0;
            try {
                ansValue = Double.parseDouble(prefs.getString("ans", "0"));
            } catch (NumberFormatException ex) {
                ansValue = 0;
            }
            String expr = equation.toString()
                    .replace("×", "*")
                    .replace("÷", "/")
                    .replace("log(", "log10(")
                    .replace("ln(", "log(")
                    .replace("sin⁻¹(", isRadian ? "asin(" : "asind(")
                    .replace("cos⁻¹(", isRadian ? "acos(" : "acosd(")
                    .replace("tan⁻¹(", isRadian ? "atan(" : "atand(")
                    .replace("sin(", isRadian ? "sin(" : "sind(")
                    .replace("cos(", isRadian ? "cos(" : "cosd(")
                    .replace("tan(", isRadian ? "tan(" : "tand(")
                    .replace("mod", "%")
                    .replace("x√", "$")
                    .replace("√", "sqrt")
                    .replace("nPr", "#")
                    .replace("nCr", "&");
            
            Function sind = new Function("sind", 1) {
                @Override
                public double apply(double... args) {
                    return Math.sin(Math.toRadians(args[0]));
                }
            };
            Function cosd = new Function("cosd", 1) {
                @Override
                public double apply(double... args) {
                    return Math.cos(Math.toRadians(args[0]));
                }
            };
            Function tand = new Function("tand", 1) {
                @Override
                public double apply(double... args) {
                    return Math.tan(Math.toRadians(args[0]));
                }
            };
            Function asind = new Function("asind", 1) {
                @Override
                public double apply(double... args) {
                    return Math.toDegrees(Math.asin(args[0]));
                }
            };
            Function acosd = new Function("acosd", 1) {
                @Override
                public double apply(double... args) {
                    return Math.toDegrees(Math.acos(args[0]));
                }
            };
            Function atand = new Function("atand", 1) {
                @Override
                public double apply(double... args) {
                    return Math.toDegrees(Math.atan(args[0]));
                }
            };

            Expression expression = new ExpressionBuilder(expr)
                    .variables("Ans")
                    .functions(sind, cosd, tand, asind, acosd, atand)
                    .operator(
                        new Operator("$", 2, true, Operator.PRECEDENCE_POWER) { public double apply(double... a) { return Math.pow(a[1], 1.0 / a[0]); } },
                        new Operator("#", 2, true, Operator.PRECEDENCE_POWER) { public double apply(double... a) { return CombinatoricsUtils.factorialDouble((int)a[0]) / CombinatoricsUtils.factorialDouble((int)(a[0] - a[1])); } },
                        new Operator("&", 2, true, Operator.PRECEDENCE_POWER) { public double apply(double... a) { return CombinatoricsUtils.binomialCoefficientDouble((int)a[0], (int)a[1]); } }
                    )
                    .build()
                    .setVariable("Ans", ansValue);
            double res = expression.evaluate();
            String formattedRes;
            if (res == (long) res) {
                formattedRes = String.valueOf((long) res);
            } else {
                formattedRes = String.valueOf(res);
            }
            historyEquations.add(equation.toString());
            historyResults.add(formattedRes);
            historyIndex = historyEquations.size();
            prefs.edit().putString("ans", formattedRes).apply();
            tvResult.setText(formattedRes);
            tvModeIndicator.setText("Decimal");
        } catch (Exception e) {
            tvResult.setText("Error");
        }
    }
}