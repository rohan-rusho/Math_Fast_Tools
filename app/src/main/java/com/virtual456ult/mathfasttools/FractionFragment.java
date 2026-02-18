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

public class FractionFragment extends Fragment {

    private TextInputEditText numeratorInput, denominatorInput;
    private Button calculateButton, copyButton, shareButton, resetButton;
    private MaterialCardView resultCard;
    private TextView resultText;
    private String resultString;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_fraction, container, false);

        numeratorInput = view.findViewById(R.id.numerator_input);
        denominatorInput = view.findViewById(R.id.denominator_input);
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
        String numeratorStr = numeratorInput.getText().toString();
        String denominatorStr = denominatorInput.getText().toString();

        if (numeratorStr.isEmpty() || denominatorStr.isEmpty()) {
            Toast.makeText(getContext(), R.string.enter_both_values, Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int numerator = Integer.parseInt(numeratorStr);
            int denominator = Integer.parseInt(denominatorStr);

            if (denominator == 0) {
                Toast.makeText(getContext(), R.string.denominator_cannot_be_zero, Toast.LENGTH_SHORT).show();
                return;
            }

            int commonDivisor = gcd(numerator, denominator);
            int simplifiedNumerator = numerator / commonDivisor;
            int simplifiedDenominator = denominator / commonDivisor;

            resultString = simplifiedNumerator + " / " + simplifiedDenominator;
            resultText.setText(resultString);
            showResultCardWithAnimation();
        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), R.string.invalid_input, Toast.LENGTH_SHORT).show();
        }
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    private void showResultCardWithAnimation() {
        resultCard.setVisibility(View.VISIBLE);
        resultCard.setAlpha(0f);
        resultCard.setTranslationY(120f);
        resultCard.animate()
                .alpha(1f)
                .translationY(0f)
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
        numeratorInput.setText("");
        denominatorInput.setText("");
        resultCard.setVisibility(View.GONE);
    }

    private void animateButton(View v) {
        v.animate().scaleX(0.95f).scaleY(0.95f).setDuration(80)
                .withEndAction(() -> v.animate().scaleX(1f).scaleY(1f).setDuration(80));
    }
}
