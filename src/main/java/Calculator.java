import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.util.HashMap;
import java.util.Map;

public class Calculator extends Application {

    
    private long num1 = 0;
    private long num2 = 0;
    private Operation currentOp = null;
    private boolean typingSecond = false;
    private NumberBase currentMode = NumberBase.DEC;

    private final TextField screen = new TextField("0");
    private final ToggleGroup modeGroup = new ToggleGroup();

    
    private final Map<Button, String> digitMap = new HashMap<>();

    @Override
    public void start(Stage window) {

        BorderPane mainLayout = new BorderPane();
        mainLayout.setPadding(new Insets(12));

       
        screen.setStyle("-fx-font-size: 28px; -fx-alignment: center-right; -fx-background-color: #000000; -fx-text-fill: white;");
        screen.setEditable(false);
        screen.setPrefHeight(70);
        mainLayout.setTop(screen);

        GridPane buttons = new GridPane();
        buttons.setHgap(6);
        buttons.setVgap(6);
        buttons.setAlignment(Pos.CENTER);

        
        HBox modeRow = new HBox(15);
        modeRow.setAlignment(Pos.CENTER_LEFT);

        RadioButton hexBtn = new RadioButton("HEX");
        RadioButton decBtn = new RadioButton("DEC");
        RadioButton octBtn = new RadioButton("OCT");
        RadioButton binBtn = new RadioButton("BIN");

        hexBtn.setToggleGroup(modeGroup);
        decBtn.setToggleGroup(modeGroup);
        octBtn.setToggleGroup(modeGroup);
        binBtn.setToggleGroup(modeGroup);

        decBtn.setSelected(true);

        modeRow.getChildren().addAll(hexBtn, decBtn, octBtn, binBtn);
        buttons.add(modeRow, 0, 0, 5, 1);

       
        String[] digits = {"A","B","C","D","E","F","7","8","9","4","5","6","1","2","3","0"};

        int r = 1;
        int c = 0;

        for (String ch : digits) {
            Button b = new Button(ch);
            b.setPrefSize(75, 65);
            b.setStyle("-fx-font-size: 20px;");

            digitMap.put(b, ch);

            if (!"0123456789".contains(ch)) {
                b.setDisable(true); 
            }

            b.setOnAction(e -> addDigit(ch));

            buttons.add(b, c, r);

            c++;
            if (c == 4) {
                c = 0;
                r++;
            }
        }

       
        String[] operators = {"÷", "×", "-", "+"};
        int opRow = 2;
        for (String op : operators) {
            Button b = new Button(op);
            b.setPrefSize(75, 65);
            b.setStyle("-fx-font-size: 22px; -fx-background-color: #ff9800; -fx-text-fill: white;");
            b.setOnAction(e -> handleOperator(op));
            buttons.add(b, 4, opRow);
            opRow++;
        }

      
        Button eq = new Button("=");
        eq.setPrefSize(75, 136);
        eq.setStyle("-fx-font-size: 26px; -fx-background-color: #000000; -fx-text-fill: white;");
        eq.setOnAction(e -> doCalculation());
        buttons.add(eq, 4, opRow, 1, 2);

       
        Button clearAll = new Button("C");
        clearAll.setPrefSize(75, 65);
        clearAll.setStyle("-fx-font-size: 20px; -fx-background-color: #f44336; -fx-text-fill: white;");
        clearAll.setOnAction(e -> reset());
        buttons.add(clearAll, 0, r);

        mainLayout.setCenter(buttons);

        
        hexBtn.selectedProperty().addListener((ob, oldV, newV) -> { if (newV) changeMode(NumberBase.HEX); });
        decBtn.selectedProperty().addListener((ob, oldV, newV) -> { if (newV) changeMode(NumberBase.DEC); });
        octBtn.selectedProperty().addListener((ob, oldV, newV) -> { if (newV) changeMode(NumberBase.OCT); });
        binBtn.selectedProperty().addListener((ob, oldV, newV) -> { if (newV) changeMode(NumberBase.BIN); });

        Scene scene = new Scene(mainLayout, 420, 620);
        window.setTitle("Programmer Calculator");
        window.setScene(scene);
        window.show();
    }

    private void changeMode(NumberBase newMode) {
        currentMode = newMode;
        enableLetters(newMode == NumberBase.HEX);
        refreshDisplay();
    }

    private void enableLetters(boolean on) {
        for (Button btn : digitMap.keySet()) {
            String txt = digitMap.get(btn);
            if ("ABCDEF".contains(txt)) {
                btn.setDisable(!on);
            }
        }
    }

    private void addDigit(String digit) {
        if (typingSecond && screen.getText().equals("0")) {
            screen.setText(digit);
            typingSecond = false;
        } else if (screen.getText().equals("0")) {
            screen.setText(digit);
        } else {
            screen.setText(screen.getText() + digit);
        }
    }

    private void handleOperator(String op) {
        try {
            String txt = screen.getText().trim();
            if (txt.isEmpty()) return;

            long value = Long.parseLong(txt, currentMode.radix());

            if (currentOp == null) {
                num1 = value;
            } else {
                num2 = value;
                num1 = currentOp.calculate(num1, num2);
                screen.setText(toStringInBase(num1));
            }

            currentOp = getOp(op);
            typingSecond = true;

        } catch (NumberFormatException e) {
            showError("Wrong characters for " + currentMode.label());
        } catch (Exception e) {
            showError(e.getMessage());
            reset();
        }
    }

    private void doCalculation() {
        if (currentOp == null) return;

        try {
            String txt = screen.getText().trim();
            if (txt.isEmpty()) return;

            num2 = Long.parseLong(txt, currentMode.radix());
            long answer = currentOp.calculate(num1, num2);

            screen.setText(toStringInBase(answer));
            num1 = answer;
            currentOp = null;
            typingSecond = true;

        } catch (NumberFormatException e) {
            showError("Invalid number");
        } catch (ArithmeticException e) {
            showError(e.getMessage());
            reset();
        }
    }

    private String toStringInBase(long val) {
        if (val == 0) return "0";
        return switch (currentMode) {
            case BIN -> Long.toBinaryString(val);
            case OCT -> Long.toOctalString(val);
            case HEX -> Long.toHexString(val).toUpperCase();
            default  -> Long.toString(val);
        };
    }

    private void refreshDisplay() {
        try {
            long v = Long.parseLong(screen.getText(), currentMode.radix());
            screen.setText(toStringInBase(v));
        } catch (Exception e) {
            
        }
    }

    private Operation getOp(String s) {
        return switch (s) {
            case "+"  -> new AddOp();
            case "-"  -> new SubOp();
            case "×"  -> new MulOp();
            case "÷"  -> new DivOp();
            default   -> null;
        };
    }

    private void reset() {
        screen.setText("0");
        num1 = 0;
        num2 = 0;
        currentOp = null;
        typingSecond = false;
    }

    private void showError(String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setTitle("Problem");
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}