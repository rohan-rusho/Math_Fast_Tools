package com.virtual456ult.mathfasttools;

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

public class PrimeCheckerFragment extends Fragment {

    private TextInputEditText numberInput;
    private Button checkButton;
    private MaterialCardView resultCard;
    private TextView resultText;
    private String resultString;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_prime_checker, container, false);

        numberInput = view.findViewById(R.id.number_input);
        checkButton = view.findViewById(R.id.check_button);
        resultCard = view.findViewById(R.id.result_card);
        resultText = view.findViewById(R.id.result_text);

        checkButton.setOnClickListener(v -> {
            animateButton(v);
            calculateResult();
        });

        return view;
    }

    private void calculateResult() {
        String numberStr = numberInput.getText().toString();

        if (numberStr.isEmpty()) {
            Toast.makeText(getContext(), R.string.enter_a_number, Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int number = Integer.parseInt(numberStr);
            if (isPrime(number)) {
                resultString = number + getString(R.string.is_a_prime_number);
            } else {
                resultString = number + getString(R.string.is_not_a_prime_number);
            }
            resultText.setText(resultString);
            showResultCardWithAnimation();
        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), R.string.invalid_input, Toast.LENGTH_SHORT).show();
        }
    }

    private boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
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

    private void animateButton(View v) {
        v.animate().scaleX(0.95f).scaleY(0.95f).setDuration(80)
                .withEndAction(() -> v.animate().scaleX(1f).scaleY(1f).setDuration(80));
    }
}
