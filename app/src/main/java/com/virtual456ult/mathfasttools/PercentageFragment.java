package com.virtual456ult.mathfasttools;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;

public class PercentageFragment extends Fragment {

    private TextInputEditText percentageInput, valueInput;
    private Button calculateButton, copyButton, shareButton, resetButton;
    private MaterialCardView resultCard;
    private TextView resultText;
    private String resultString;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_percentage, container, false);

        percentageInput = view.findViewById(R.id.percentage_input);
        valueInput = view.findViewById(R.id.value_input);
        calculateButton = view.findViewById(R.id.calculate_button);
        resultCard = view.findViewById(R.id.result_card);
        resultText = view.findViewById(R.id.result_text);
        copyButton = view.findViewById(R.id.copy_button);
        shareButton = view.findViewById(R.id.share_button);
        resetButton = view.findViewById(R.id.reset_button);

        calculateButton.setOnClickListener(v -> {
            animateButton(v);
            calculateResult();
        });

        copyButton.setOnClickListener(v -> {
            animateButton(v);
            copyResult();
        });

        shareButton.setOnClickListener(v -> {
            animateButton(v);
            shareResult();
        });

        resetButton.setOnClickListener(v -> {
            animateButton(v);
            resetFields();
        });

        return view;
    }

    private void calculateResult() {
        String percentageStr = percentageInput.getText().toString();
        String valueStr = valueInput.getText().toString();

        if (percentageStr.isEmpty() || valueStr.isEmpty()) {
            Toast.makeText(getContext(), R.string.enter_both_values, Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double percentage = Double.parseDouble(percentageStr);
            double value = Double.parseDouble(valueStr);
            double result = (percentage / 100) * value;
            resultString = String.valueOf(result);
            resultText.setText(resultString);
            showResultCardWithAnimation();
        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), R.string.invalid_input, Toast.LENGTH_SHORT).show();
        }
    }

    private void showResultCardWithAnimation() {
        resultCard.setAlpha(0f);
        resultCard.setVisibility(View.VISIBLE);
        resultCard.animate()
                .alpha(1f)
                .setDuration(400)
                .start();
    }

    private void copyResult() {
        ClipboardManager clipboard = (ClipboardManager) requireContext().getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("Result", resultString);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(getContext(), R.string.copied, Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, resultString);
        startActivity(Intent.createChooser(intent, getString(R.string.share_result)));
    }

    private void resetFields() {
        percentageInput.setText("");
        valueInput.setText("");
        resultCard.setVisibility(View.INVISIBLE);
    }

    private void animateButton(View v) {
        v.animate().scaleX(0.95f).scaleY(0.95f).setDuration(80)
                .withEndAction(() -> v.animate().scaleX(1f).scaleY(1f).setDuration(80));
    }
}
