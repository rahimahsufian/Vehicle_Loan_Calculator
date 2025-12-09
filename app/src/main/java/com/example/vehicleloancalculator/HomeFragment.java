package com.example.vehicleloancalculator;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;

public class HomeFragment extends Fragment {

    EditText vehiclePrice, downPayment, loanPeriod, interestRate;
    Button calculateBtn, resetBtn;
    TextView result;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // Toolbar
        Toolbar toolbar = view.findViewById(R.id.toolbarHome);
        toolbar.setTitleTextColor(getResources().getColor(R.color.white));

        // UI Components
        vehiclePrice = view.findViewById(R.id.vehiclePrice);
        downPayment = view.findViewById(R.id.downPayment);
        loanPeriod = view.findViewById(R.id.loanPeriod);
        interestRate = view.findViewById(R.id.interestRate);
        calculateBtn = view.findViewById(R.id.calculateBtn);
        resetBtn = view.findViewById(R.id.resetBtn);
        result = view.findViewById(R.id.result);


        calculateBtn.setOnClickListener(v -> calculateLoan());
        resetBtn.setOnClickListener(v -> resetFields());

        return view;
    }

    private void resetFields() {
        vehiclePrice.setText("");
        downPayment.setText("");
        loanPeriod.setText("");
        interestRate.setText("");
        result.setText("");

        Toast.makeText(getActivity(), "Form reset", Toast.LENGTH_SHORT).show();
    }

    private void openGitHub() {
        String url = "https://github.com/your-repo"; // Tukar URL repo anda
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        startActivity(intent);
    }

    private void calculateLoan() {

        if (
                vehiclePrice.getText().toString().isEmpty() ||
                        downPayment.getText().toString().isEmpty() ||
                        loanPeriod.getText().toString().isEmpty() ||
                        interestRate.getText().toString().isEmpty()
        ) {
            Toast.makeText(getActivity(), "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        double price = Double.parseDouble(vehiclePrice.getText().toString());
        double dp = Double.parseDouble(downPayment.getText().toString());
        int years = Integer.parseInt(loanPeriod.getText().toString());
        double rate = Double.parseDouble(interestRate.getText().toString());

        if (price <= 0 || dp < 0 || years <= 0 || rate <= 0) {
            Toast.makeText(getActivity(), "Invalid value entered", Toast.LENGTH_SHORT).show();
            return;
        }

        if (dp > price) {
            Toast.makeText(getActivity(), "Down Payment cannot exceed Vehicle Price", Toast.LENGTH_SHORT).show();
            return;
        }

        double loanAmount = price - dp;
        double totalInterest = loanAmount * (rate / 100) * years;
        double totalPayment = loanAmount + totalInterest;
        double monthlyPayment = totalPayment / (years * 12);

        // Format semua nilai kepada 2 tempat perpuluhan
        String output =
                "Loan Amount: RM" + String.format("%.2f", loanAmount) +
                        "\nTotal Interest: RM" + String.format("%.2f", totalInterest) +
                        "\nTotal Payment: RM" + String.format("%.2f", totalPayment) +
                        "\nMonthly Payment: RM" + String.format("%.2f", monthlyPayment);

        result.setText(output);
    }

}
