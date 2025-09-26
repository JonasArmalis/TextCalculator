package com.example.textcalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextInput;
    private Spinner spinnerMetric;
    private Button buttonCalculate;
    private TextView textViewResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editTextInput   = findViewById(R.id.editTextInput);
        spinnerMetric   = findViewById(R.id.spinnerMetric);
        buttonCalculate = findViewById(R.id.buttonCalculate);
        textViewResult  = findViewById(R.id.textViewResult);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.metrics_options,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerMetric.setAdapter(adapter);

        buttonCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String input = editTextInput.getText().toString();

                if (input.trim().isEmpty()) {
                    Toast.makeText(MainActivity.this, R.string.toast_empty_input, Toast.LENGTH_SHORT).show();
                    return;
                }

                String selected = spinnerMetric.getSelectedItem().toString();
                int result;

                if (selected.equals(getString(R.string.metric_sentences))) {
                    result = MetricsCalculator.countSentencesRegex(input);
                } else if (selected.equals(getString(R.string.metric_words))) {
                    result = MetricsCalculator.countWordsNoRegex(input);
                } else if (selected.equals(getString(R.string.metric_punctuations))) {
                    result = MetricsCalculator.countPunctuationsNoRegex(input);
                } else if (selected.equals(getString(R.string.metric_numbers))) {
                    result = MetricsCalculator.countNumbersRegex(input);
                } else {
                    result = 0;
                }

                textViewResult.setText(getString(R.string.result_label, selected, result));
            }
        });


    }
}