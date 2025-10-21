package com.example.parcialandres_1097491500;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    EditText num1, num2;
    TextView resultado;
    Button btnSuma, btnResta, btnMulti, btnDiv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        num1 = findViewById(R.id.num1);
        num2 = findViewById(R.id.num2);
        resultado = findViewById(R.id.resultado);
        btnSuma = findViewById(R.id.btnSuma);
        btnResta = findViewById(R.id.btnResta);
        btnMulti = findViewById(R.id.btnMulti);
        btnDiv = findViewById(R.id.btnDiv);

        btnSuma.setOnClickListener(v -> calcular('+'));
        btnResta.setOnClickListener(v -> calcular('-'));
        btnMulti.setOnClickListener(v -> calcular('*'));
        btnDiv.setOnClickListener(v -> calcular('/'));
    }

    private void calcular(char operacion) {
        double n1, n2, res = 0;
        if (num1.getText().toString().isEmpty() || num2.getText().toString().isEmpty()) return;

        n1 = Double.parseDouble(num1.getText().toString());
        n2 = Double.parseDouble(num2.getText().toString());

        switch (operacion) {
            case '+':
                res = n1 + n2;
                break;
            case '-':
                res = n1 - n2;
                break;
            case '*':
                res = n1 * n2;
                break;
            case '/':
                if (n2 != 0)
                    res = n1 / n2;
                else
                    res = 0;
                break;
        }
        resultado.setText(getString(R.string.resultado_text, res));
    }
}
