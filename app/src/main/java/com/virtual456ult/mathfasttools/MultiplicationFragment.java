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
import java.util.Random;

public class MultiplicationFragment extends Fragment {

    private TextInputEditText fromInput, toInput;
    private Button generateButton, revealButton, newProblemButton;
    private MaterialCardView problemCard;
    private TextView problemText, answerText;
    private String problemString, answerString;
    private int num1, num2;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_multiplication, container, false);

        fromInput = view.findViewById(R.id.from_input);
        toInput = view.findViewById(R.id.to_input);
        generateButton = view.findViewById(R.id.generate_button);
        problemCard = view.findViewById(R.id.problem_card);
        problemText = view.findViewById(R.id.problem_text);
        revealButton = view.findViewById(R.id.reveal_button);
        answerText = view.findViewById(R.id.answer_text);
        newProblemButton = view.findViewById(R.id.new_problem_button);

        generateButton.setOnClickListener(v -> {
            animateButton(v);
            generateProblem();
        });

        revealButton.setOnClickListener(v -> {
            animateButton(v);
            revealAnswer();
        });

        newProblemButton.setOnClickListener(v -> {
            animateButton(v);
            generateProblem();
        });

        return view;
    }

    private void generateProblem() {
        String fromStr = fromInput.getText().toString();
        String toStr = toInput.getText().toString();

        if (fromStr.isEmpty() || toStr.isEmpty()) {
            Toast.makeText(getContext(), R.string.enter_a_range, Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int from = Integer.parseInt(fromStr);
            int to = Integer.parseInt(toStr);

            if (from > to) {
                Toast.makeText(getContext(), R.string.from_value_cannot_be_greater, Toast.LENGTH_SHORT).show();
                return;
            }

            Random random = new Random();
            num1 = random.nextInt((to - from) + 1) + from;
            num2 = random.nextInt((to - from) + 1) + from;

            problemString = num1 + " x " + num2 + " = ?";
            answerString = String.valueOf(num1 * num2);

            problemText.setText(problemString);
            answerText.setVisibility(View.GONE);
            revealButton.setVisibility(View.VISIBLE);
            showProblemCardWithAnimation();
        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), R.string.invalid_input, Toast.LENGTH_SHORT).show();
        }
    }

    private void revealAnswer() {
        answerText.setText(answerString);
        answerText.setVisibility(View.VISIBLE);
        revealButton.setVisibility(View.GONE);
    }

    private void showProblemCardWithAnimation() {
        problemCard.setVisibility(View.VISIBLE);
        problemCard.setAlpha(0f);
        problemCard.setTranslationY(120f);
        problemCard.animate()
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
