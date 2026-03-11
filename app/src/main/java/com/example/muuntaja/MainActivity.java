package com.example.muuntaja;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText EuroInput;
    Button USDButton;
    Button GDPButton;
    TextView ResultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EuroInput = findViewById(R.id.EuroInput);
        USDButton = findViewById(R.id.USDButton);
        GDPButton = findViewById(R.id.GDPButton);
        ResultText = findViewById(R.id.ResultText);

        USDButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                double euro = Double.parseDouble(EuroInput.getText().toString());
                double usd = euro * 1.05;

                String result = String.format("$%.2f", usd);
                ResultText.setText(result);
            }
        });

        GDPButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                double euro = Double.parseDouble(EuroInput.getText().toString());
                double gbp = euro * 0.83;

                String result = String.format("£%.2f", gbp);
                ResultText.setText(result);
            }
        });
    }
}