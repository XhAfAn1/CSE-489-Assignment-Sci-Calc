# Scientific Calculator

An Android application developed as an assignment for CSE-489. This app provides a full suite of scientific calculation features, modeled visually and functionally after the classic Casio fx-991CW ClassWiz calculator.

## Key Features

*   **Complete Scientific Suite**: Supports advanced operations including Exponents, Square & Nth Roots, Logs (base 10 and natural log), and Modulo arithmetic.
*   **Trigonometry with Angle Modes**: Compute `sin`, `cos`, `tan`, and their inverse functions (`asin`, `acos`, `atan`). Effortlessly toggle between **Degree** and **Radian** modes.
*   **Fraction & Decimal Formatting**: Instantly convert complex decimals back into standard fraction formats (like `153/8`) using the dedicated `■/□` toggle.
*   **Combinatorics Sub-Engine**: Built-in support for permutations (`nPr`) and combinations (`nCr`) perfect for probability and statistics equations.
*   **History & Memory**: Remembers past equations and their results. Cycle through your previous math operations using the `∧` and `v` navigation arrows, or instantly recall your last result using the `Ans` button.
*   **Shift Functionality**: Deeply integrates a `SHIFT` toggle feature (indicated by `↑`) allowing the keys to handle secondary calculations seamlessly without cluttering the screen.

## Technologies Used

*   **Java**: Core logic and calculating methodology.
*   **Exp4j**: Mathematical expression evaluator, highly customized with manual overrides to perfectly evaluate Angle modes and Combinatorics.
*   **Apache Commons Math**: Used to precisely calculate fraction numerators/denominators and handle combinatoric factorials.
*   **XML (Android Canvas/ConstraintLayout)**: Rebuilt the physical interface element-by-element using Material Components.
